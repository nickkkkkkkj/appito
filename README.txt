INSTALL: copy grammar.apk to the phone and open it (allow "install unknown apps").

SIGNING: all releases must use the same keystore (alias: app).
Certificate SHA-256: 973043b77a71939d678123df1a1ae5ec7cdc0042ec04337d218c41a0a2742b80
The keystore is not part of this folder. Keep two private backups of release.jks and its password
(password manager plus offline drive). If either is lost, updates cannot be installed over the app.
Never commit them.

GITHUB ACTIONS: Settings > Secrets and variables > Actions, add
  KEYSTORE_BASE64  (output of: base64 -w0 release.jks ; macOS: base64 -i release.jks)
  KEYSTORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD
Then run the "release-apk" workflow (or push a tag such as v1.6).
Raise versionCode in app/build.gradle for every update.
