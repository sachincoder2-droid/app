package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;

/* JADX INFO: loaded from: classes2.dex */
public interface AeadFactory {
    Aead createAead(byte[] bArr);

    int getKeySizeInBytes();
}
