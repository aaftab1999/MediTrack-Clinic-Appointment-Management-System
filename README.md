Every member follows this workflow:

Git branching strategy
Branches:

main — always runnable/demoable. Merge only from develop through PR.
develop — integration branch. Feature PRs target this branch.
feature/m1-main-appointment
feature/m2-entities-core
feature/m3-services-datastore
feature/m4-utils-tests-docs
docs/m4-documentation
fix/<short-description>

git clone <your-github-repo-url>
git checkout develop
git pull origin develop
git checkout -b feature/m2-entities-core

# work only on your assigned files
git add src/main/java/com/airtribe/meditrack/entity
git commit -m "feat(entity): add Person, Doctor and Patient classes"
git push -u origin feature/m2-entities-core
Before opening or updating a PR:

git checkout develop
git pull origin develop
git checkout feature/m2-entities-core
git merge develop
# fix conflicts only in your own branch, then compile and run TestRunner
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.meditrack.test.TestRunner
git add <only-your-files>
git commit -m "fix(entity): correct Doctor clone behaviour"
git push
PR rules:

One branch = one feature area.
Target branch is develop, never main, except the final release PR.
Author cannot approve their own PR.
PR description must state: files changed, how to test, TestRunner result.
Delete the feature branch after merge.
Never force-push a shared branch. Never commit out/, data/, .class files, or IDE files.
Commit format: feat(entity): ..., feat(service): ..., fix(util): ..., docs: ..., test: ....



# MediTrack — Clinic & Appointment Management System

Core Java console application for managing doctors, patients, appointments and bills.

## Features
- Add/list/search doctors and patients
- Book, cancel, complete and reschedule appointments
- Prevent double booking, past booking and booking outside clinic hours
- Generate bills with insurance discount and tax
- Immutable BillSummary
- CSV export/import, serialized backup, manual tests

## Setup
Requires JDK 17+.

javac -d out $(find src -name "*.java")
java -cp out com.airtribe.meditrack.Main
java -cp out com.airtribe.meditrack.test.TestRunner

Demo data is loaded automatically: 3 doctors, 2 patients, 1 appointment.

## Sample flow
1. Choose 6 to list doctors.
2. Choose 3 and book an appointment using format yyyy-MM-dd HH:mm.
3. Choose 8 to list appointments.
4. Choose 5, enter the appointment ID, and view the generated bill.
5. Choose 11 to export CSV files into data/.

## Project structure
src/main/java/com/airtribe/meditrack/
  Main.java, constants/, entity/, service/, util/, exception/, interfaces/, test/
docs/ JVM_Report.md, Setup_Instructions.md, Design_Decisions.md

## Team
Aftab: Lead, Main and AppointmentService
Shashank: Entities, constants, exceptions, interfaces
Akhil: DataStore, DoctorService, PatientService
Sriraman: Utilities, TestRunner, documentation

## Notes
- No external libraries are required.
- Clinic hours: 09:00–17:00. Tax: 5%. Insurance discount: 10%.