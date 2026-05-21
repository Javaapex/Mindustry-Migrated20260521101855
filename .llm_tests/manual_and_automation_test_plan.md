**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AndroidLauncher.onCreate` | Handles Android app creation | No exceptions thrown |
| `AndroidRhinoContext.enter` | Prepares Rhino context for Android | Returns a valid Rhino context |
| `Annotations.Replace` | Checks if a method overrides others | Throws an exception if not overridden |
| `Annotations.Final` | Checks if a method is final in implementing classes | Throws an exception if not final |
| `Annotations.SyncField` | Checks if a field is synced | Returns true if synced, false otherwise |
| `Annotations.SyncLocal` | Checks if a field is synced locally | Returns true if synced locally, false otherwise |
| `Annotations.NoSync` | Checks if a field is not synced | Returns true if not synced, false otherwise |

### Automated Test Plan

#### Integration/API Checks

* Test Android app creation and launch
* Test Rhino context preparation and usage
* Test annotations (Replace, Final, SyncField, SyncLocal, NoSync)

#### Regression Suite

* Test Android app functionality (e.g. file chooser, permissions)
* Test Rhino context functionality (e.g. script execution)
* Test annotations functionality (e.g. method overriding, field syncing)

### Manual Test Cases

#### Top User Flows

1. **Launch Android App**
	* Steps:
		1. Install and launch the Android app
		2. Verify the app launches without errors
	* Expected Result: The app launches successfully
2. **Choose File**
	* Steps:
		1. Launch the file chooser dialog
		2. Select a file and verify it is chosen
	* Expected Result: The chosen file is displayed in the app
3. **Grant Permissions**
	* Steps:
		1. Request permission to access a specific resource
		2. Grant the permission and verify the app functions correctly
	* Expected Result: The app functions correctly with the granted permission

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ `AndroidLauncher.onCreate` (Android API changes)
	+ `AndroidRhinoContext.enter` (Rhino context preparation changes)
	+ `Annotations.Replace`, `Annotations.Final`, `Annotations.SyncField`, `Annotations.SyncLocal`, `Annotations.NoSync` (Annotation changes)
	+ Integration/API checks (e.g. Android API changes, Rhino context changes)
	+ Regression suite (e.g. Android app functionality changes, Rhino context changes)