package com.google.crypto.tink.tinkkey;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class SecretKeyAccess {
    private SecretKeyAccess() {
    }

    public static KeyAccess insecureSecretAccess() {
        return KeyAccess.secretAccess();
    }
}
