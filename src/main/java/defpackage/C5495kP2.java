package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: kP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5495kP2 {
    public final String a;
    public final InterfaceC0145Bj2 b;
    public final InterfaceC0145Bj2 c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public C5495kP2(String str, InterfaceC0145Bj2 interfaceC0145Bj2, InterfaceC0145Bj2 interfaceC0145Bj3, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        interfaceC0145Bj3 = (i & 4) != 0 ? null : interfaceC0145Bj3;
        str2 = (i & 8) != 0 ? "" : str2;
        str3 = (i & 16) != 0 ? "" : str3;
        z = (i & 32) != 0 ? false : z;
        z2 = (i & 64) != 0 ? false : z2;
        z3 = (i & 128) != 0 ? false : z3;
        z4 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? false : z4;
        this.a = str;
        this.b = interfaceC0145Bj2;
        this.c = interfaceC0145Bj3;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final void a() {
        this.b.b();
        InterfaceC0145Bj2 interfaceC0145Bj2 = this.c;
        if (interfaceC0145Bj2 != null) {
            interfaceC0145Bj2.b();
        }
    }
}
