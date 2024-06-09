# Library borrowing: kiosk mode

A full-screen kiosk for the self-service desk that resets itself after every borrower and has an operator fallback.

```
1. aar files -> app/libs/
2. face.license=... in local.properties
3. open in Android Studio, run on an arm64 phone
```

Tap the screen to start a check. Long-press anywhere to open the operator PIN prompt.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.
Part of a bigger sign-up flow? There is a server-side agent for the whole thing: [FaceOnLive/idv-agent](https://github.com/faceonlive/idv-agent).

MIT.
