package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: Du1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0396Du1 extends AbstractC2371Wu1 {
    public static final C0396Du1 e;
    public static final C0396Du1 g;
    public final /* synthetic */ int c;
    public static final C0396Du1 d = new C0396Du1(1, 2, 0);
    public static final C0396Du1 f = new C0396Du1(1, 2, 2);

    static {
        int i = 1;
        e = new C0396Du1(i, i, 1);
        int i2 = 1;
        g = new C0396Du1(i2, i2, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0396Du1(int i, int i2, int i3) {
        super(i, i2);
        this.c = i3;
    }

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        int iC;
        int iO;
        switch (this.c) {
            case 0:
                Object objA = ((InterfaceC0035Ai0) c1961Sw.f(0)).a();
                C5695l9 c5695l9 = (C5695l9) c1961Sw.f(1);
                int iE = c1961Sw.e(0);
                c5695l9.getClass();
                c2878ad2.Q(c2878ad2.c(c5695l9), objA);
                interfaceC5041ii.c(iE, objA);
                interfaceC5041ii.b(objA);
                break;
            case 1:
                C5695l9 c5695l10 = (C5695l9) c1961Sw.f(0);
                int iE2 = c1961Sw.e(0);
                interfaceC5041ii.h();
                c5695l10.getClass();
                interfaceC5041ii.a(iE2, c2878ad2.y(c2878ad2.c(c5695l10)));
                break;
            case 2:
                Object objF = c1961Sw.f(0);
                C5695l9 c5695l11 = (C5695l9) c1961Sw.f(1);
                int iE3 = c1961Sw.e(0);
                if (objF instanceof C8185uS1) {
                    ((ArrayList) c8711wQ.c).add(((C8185uS1) objF).a);
                }
                int iC2 = c2878ad2.c(c5695l11);
                int iG = c2878ad2.g(c2878ad2.I(iC2, iE3));
                Object[] objArr = c2878ad2.c;
                Object obj = objArr[iG];
                objArr[iG] = objF;
                if (obj instanceof C8185uS1) {
                    int iO2 = c2878ad2.o() - c2878ad2.I(iC2, iE3);
                    C8185uS1 c8185uS1 = (C8185uS1) obj;
                    C5695l9 c5695l12 = c8185uS1.b;
                    if (c5695l12 == null || !c5695l12.a()) {
                        iC = -1;
                        iO = -1;
                    } else {
                        iC = c2878ad2.c(c5695l12);
                        iO = c2878ad2.o() - c2878ad2.f(c2878ad2.p(c2878ad2.q(iC) + iC), c2878ad2.b);
                    }
                    c8711wQ.j(c8185uS1.a, iO2, iC, iO);
                } else if (obj instanceof BO1) {
                    ((BO1) obj).c();
                }
                break;
            default:
                Object objF2 = c1961Sw.f(0);
                int iE4 = c1961Sw.e(0);
                if (objF2 instanceof C8185uS1) {
                    ((ArrayList) c8711wQ.c).add(((C8185uS1) objF2).a);
                }
                int iG2 = c2878ad2.g(c2878ad2.I(c2878ad2.t, iE4));
                Object[] objArr2 = c2878ad2.c;
                Object obj2 = objArr2[iG2];
                objArr2[iG2] = objF2;
                if (obj2 instanceof C8185uS1) {
                    c8711wQ.j(((C8185uS1) obj2).a, c2878ad2.o() - c2878ad2.I(c2878ad2.t, iE4), -1, -1);
                } else if (obj2 instanceof BO1) {
                    ((BO1) obj2).c();
                }
                break;
        }
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String b(int i) {
        switch (this.c) {
            case 0:
                return AbstractC8909x83.d(i, 0) ? "insertIndex" : super.b(i);
            case 1:
                return AbstractC8909x83.d(i, 0) ? "insertIndex" : super.b(i);
            case 2:
                return AbstractC8909x83.d(i, 0) ? "groupSlotIndex" : super.b(i);
            default:
                return AbstractC8909x83.d(i, 0) ? "groupSlotIndex" : super.b(i);
        }
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        switch (this.c) {
            case 0:
                if (AbstractC9445z83.a(i, 0)) {
                    return "factory";
                }
                return AbstractC9445z83.a(i, 1) ? "groupAnchor" : super.c(i);
            case 1:
                return AbstractC9445z83.a(i, 0) ? "groupAnchor" : super.c(i);
            case 2:
                if (AbstractC9445z83.a(i, 0)) {
                    return "value";
                }
                return AbstractC9445z83.a(i, 1) ? "anchor" : super.c(i);
            default:
                return AbstractC9445z83.a(i, 0) ? "value" : super.c(i);
        }
    }
}
