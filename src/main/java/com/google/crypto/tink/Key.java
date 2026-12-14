package com.google.crypto.tink;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Key {
    public abstract boolean equalsKey(Key key);

    @Nullable
    public abstract Integer getIdRequirementOrNull();

    public abstract Parameters getParameters();
}
