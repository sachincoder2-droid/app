package com.google.crypto.tink.tinkkey;

import com.google.crypto.tink.KeyTemplate;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface TinkKey {
    KeyTemplate getKeyTemplate();

    boolean hasSecret();
}
