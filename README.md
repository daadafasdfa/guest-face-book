# Guests and faces: enrol and identify

Keeps a small on-device gallery of guests: enrol someone once, then ask who is this for any photo.

Usable as a starting point; not hardened for production.

## Run it

- [ ] The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- [ ] You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- [ ] Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
- [ ] Plug in an arm64 phone and run the `app` configuration.
- [ ] Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## Before you use this for real

- [ ] Get consent and write down how long you keep each guest's face
- [ ] Measure the threshold on your own devices and lighting (the numbers here are a first guess)
- [ ] Provide a path for people the camera fails; a face check should never be the only way in
- [ ] Remove `allowBackup`-style leaks: check where the gallery and logs end up on the device
- [ ] Re-test after every SDK update, and pin the aar version you ship
- [ ] Guests are often tired and in travel clothes with phones in hand; give them a retry before you send them to the desk.

## Credits

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.
