package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: dp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3731dp implements InterfaceC4405gK2, InterfaceC4333g40 {
    public int O;

    public boolean c(int i, String str) {
        if (i > 0) {
            LS1 ls1 = AbstractC3999ep.a;
            if (i == AbstractC3999ep.c || i == AbstractC3999ep.d) {
                return false;
            }
        }
        return (i > 0 && i == this.O && AbstractC6673oo.a(str).a == 1) ? false : true;
    }

    @Override // defpackage.InterfaceC4333g40
    public int d(Context context, String str) {
        return this.O;
    }

    @Override // defpackage.InterfaceC4333g40
    public int e(Context context, String str, boolean z) {
        return 0;
    }

    @Override // defpackage.InterfaceC4405gK2
    public int j() {
        return this.O;
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed r(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return abstractC0430Ed3;
    }

    @Override // defpackage.InterfaceC4405gK2
    public int s() {
        return 0;
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed t(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return j < ((long) this.O) * 1000000 ? abstractC0430Ed : abstractC0430Ed2;
    }
}
