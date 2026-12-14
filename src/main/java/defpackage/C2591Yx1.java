package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Yx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2591Yx1 extends IOException {
    public final String O;

    public C2591Yx1(String str) {
        super("read_url blocked: ".concat(str));
        this.O = str;
    }
}
