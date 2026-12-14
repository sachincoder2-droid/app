package defpackage;

import android.os.Build;

/* JADX INFO: renamed from: zp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9624zp extends AbstractC3631dS {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9624zp(AbstractC4434gS abstractC4434gS, int i) {
        super(abstractC4434gS);
        this.b = i;
    }

    @Override // defpackage.AbstractC3631dS
    public final int a() {
        switch (this.b) {
            case 0:
                return 6;
            case 1:
                return 5;
            case 2:
                return 7;
            case 3:
                return 7;
            default:
                return 9;
        }
    }

    @Override // defpackage.AbstractC3631dS
    public final boolean b(C9006xW2 c9006xW2) {
        switch (this.b) {
            case 0:
                return c9006xW2.j.b;
            case 1:
                return c9006xW2.j.d;
            case 2:
                return c9006xW2.j.a == 2;
            case 3:
                int i = c9006xW2.j.a;
                return i == 3 || (Build.VERSION.SDK_INT >= 30 && i == 6);
            default:
                return c9006xW2.j.e;
        }
    }

    @Override // defpackage.AbstractC3631dS
    public final boolean c(Object obj) {
        switch (this.b) {
            case 0:
                return !((Boolean) obj).booleanValue();
            case 1:
                return !((Boolean) obj).booleanValue();
            case 2:
                C5599kn1 c5599kn1 = (C5599kn1) obj;
                return (c5599kn1.a && c5599kn1.b) ? false : true;
            case 3:
                C5599kn1 c5599kn2 = (C5599kn1) obj;
                return !c5599kn2.a || c5599kn2.c;
            default:
                return !((Boolean) obj).booleanValue();
        }
    }
}
