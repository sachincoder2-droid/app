package com.google.crypto.tink.subtle.prf;

import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public interface StreamingPrf {
    InputStream computePrf(byte[] bArr);
}
