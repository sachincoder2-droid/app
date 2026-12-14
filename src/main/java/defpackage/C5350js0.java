package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: js0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5350js0 extends IOException {
    public final String O;

    public C5350js0(String str) {
        super("HostPolicy: ".concat(str));
        this.O = str;
    }
}
