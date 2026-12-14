package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: rl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7466rl1 implements InterfaceC7734sl1 {
    public final C9610zl1 a;
    public final String b = "wake_heads";
    public final float c = 0.18f;

    public C7466rl1(Context context) {
        this.a = new C9610zl1(context);
    }

    @Override // defpackage.InterfaceC7734sl1
    public final void a() {
        C9610zl1 c9610zl1 = this.a;
        C5207jK2 c5207jK2 = c9610zl1.a;
        if (c5207jK2 != null) {
            c5207jK2.h();
        }
        c9610zl1.c = 0;
        c9610zl1.d = 0.0f;
    }

    @Override // defpackage.InterfaceC7734sl1
    public final float b() {
        return this.c;
    }

    @Override // defpackage.InterfaceC7734sl1
    public final float c(int i, byte[] bArr) {
        C9610zl1 c9610zl1 = this.a;
        c9610zl1.a(i, bArr);
        float f = c9610zl1.d;
        c9610zl1.d = 0.0f;
        return f;
    }

    @Override // defpackage.InterfaceC7734sl1
    public final void close() {
    }

    @Override // defpackage.InterfaceC7734sl1
    public final String d() {
        return this.b;
    }
}
