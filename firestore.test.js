const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_user_001";
const BOB_UID = "bob_user_002";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write any user subcollection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("bookmarks").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("reminders").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("symptomLogs").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("drug_acetaminophen").set({
      userId: ALICE_UID,
      targetId: "acetaminophen",
      itemType: "DRUG",
      titleFa: "استامینوفن",
      subtitleLatin: "Acetaminophen",
      categoryFa: "مسکن و تب‌بر",
      createdAt: new Date(Date.now() - 1000),
    })
  );
});

test("Owner can create, list, and delete bookmarks; rejects extra id key or cross-user access", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 1000);

  // Empty list query succeeds without undefined property error
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").get());

  // Valid create (no @DocumentId id field)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("drug_acetaminophen").set({
      userId: ALICE_UID,
      targetId: "acetaminophen",
      itemType: "DRUG",
      titleFa: "استامینوفن",
      subtitleLatin: "Acetaminophen",
      categoryFa: "مسکن و تب‌بر",
      createdAt: now,
    })
  );

  // Reject ghost field / @DocumentId id field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("drug_ibuprofen").set({
      id: "drug_ibuprofen",
      userId: ALICE_UID,
      targetId: "ibuprofen",
      itemType: "DRUG",
      titleFa: "ایبوپروفن",
      subtitleLatin: "Ibuprofen",
      categoryFa: "ضد التهاب",
      createdAt: now,
    })
  );

  // Reject invalid itemType
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("bad_type").set({
      userId: ALICE_UID,
      targetId: "x",
      itemType: "OTHER",
      titleFa: "عنوان",
      subtitleLatin: "Test",
      categoryFa: "عمومی",
      createdAt: now,
    })
  );

  // Cross-user isolation
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("bookmarks").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("drug_acetaminophen").delete());

  // Owner delete succeeds
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("drug_acetaminophen").delete()
  );
});

test("Owner can create, partial-update, and delete medication reminders; blocks createdAt tamper and invalid hour", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_1").set({
      userId: ALICE_UID,
      drugNameFa: "متفورمین ۵۰۰",
      latinName: "Metformin",
      dosageNote: "یک قرص همراه شام",
      hour: 20,
      minute: 30,
      frequencyLabel: "روزی یک بار",
      enabled: true,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Partial update toggling enabled & updatedAt
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_1").update({
      enabled: false,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject immutable createdAt mutation
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_1").update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject invalid hour (25)
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_1").update({
      hour: 25,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_2").set({
      userId: ALICE_UID,
      drugNameFa: "آموکسی‌سیلین",
      latinName: "Amoxicillin",
      dosageNote: "یک کپسول",
      hour: 8,
      minute: 0,
      frequencyLabel: "هر ۸ ساعت",
      enabled: true,
      createdAt: new Date(Date.now() + 60000),
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Cross-user update denied
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_1").update({
      enabled: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("Owner can create, list, and delete symptomLogs; rejects oversized arrays or updates", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("symptomLogs").doc("log_1").set({
      userId: ALICE_UID,
      symptomsSummary: "تب خفیف و سردرد از دیشب",
      urgencyLevel: "ROUTINE",
      urgencyLabelFa: "مراقبت خانگی و پایش",
      possibleCauses: ["سرماخوردگی ویروسی", "خستگی و کم‌آبی"],
      redFlags: ["تب بالای ۳۹.۵ درجه", "سفتی گردن"],
      recommendedSpecialist: "پزشک عمومی یا داخلی",
      selfCareAdvice: "استراحت کافی و نوشیدن مایعات گرم.",
      createdAt: now,
    })
  );

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("symptomLogs").get());

  // Updates are disabled on immutable logs
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("symptomLogs").doc("log_1").update({
      urgencyLevel: "URGENT",
    })
  );

  // Bounded list check (>10 items fails)
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("symptomLogs").doc("log_too_many").set({
      userId: ALICE_UID,
      symptomsSummary: "تست",
      urgencyLevel: "SOON",
      urgencyLabelFa: "ویزیت پزشک",
      possibleCauses: ["1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"],
      redFlags: [],
      recommendedSpecialist: "داخلی",
      selfCareAdvice: "",
      createdAt: now,
    })
  );
});
