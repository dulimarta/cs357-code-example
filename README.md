# How to Use The Examples

Each of the subdirectory under this repo is either an Android Studio project or
an Xcode project. When opening a specific project, be sure to navigate Android Studio
or Xcode to open one **of the subdirectories** (instead of opening the entire repo).
Otherwise, XCode/Android Studio will not be properly configured.

## Build Instructions

### JDK versions vs. Gradle versions

Android Studio depends on the Java JDK to build a project. However, JDK installations
may differ from one machine to the other. For this reason, the JDK path is not
hard coded into the project settings. In addition, the Gradle build tool also is
designed to be compatible with specific JDK versions.

Therefore, when opening an Android Studio example, expect to see of the following
errors:

* JDK is not configured, or
* The installed JDK on your machines is incompatible with Gradle version

  ![Gradle error](./gradle-error.png)

  To fix this error:
  (a) Click the "Change Gradle JDK configuration" link, or
  (b) Settings => Build, Execution, Deployment => Build Tools => Gradle. In the
      new window, set "Distribution" to "wrapper" and "Gradle JDK" to the correct
      JDK installation path on your machine

Check the [Gradle/JDK compatibility matrix](https://docs.gradle.org/current/userguide/compatibility.html)
for more details.

Anytime you change project configuration, Android Studio has to resync and this
process **may take a while**. So be patient, before you try to experiment with
the example

In case you receive the following error:

```text
Unsupported Modules Detected: Compilation is not supported for following modules:.

Unfortunately you can't have non-Gradle Java modules and Android-Gradle modules
in one project.
```

1. File => Invalidate Cache => (Select both "Clear file system..." and
   "Clear VCS Log..."), then click "Invalidate and Restart".
2. Close the project
3. Close Android Studio
4. Delete the `.idea` directory
5. Delete all `.iml` files
6. Reopen the project in Android Studio.

Reference: [StackOverflow](https://stackoverflow.com/questions/28668252/android-studio-error-unsupported-modules-detected-compilation-is-not-supported)
