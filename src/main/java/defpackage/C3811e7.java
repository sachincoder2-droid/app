package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: e7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3811e7 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3811e7(int i, Collection collection) {
        super(1);
        this.P = 7;
        this.Q = i;
        this.R = collection;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String strG;
        switch (this.P) {
            case 0:
                InterfaceC0139Bi0 interfaceC0139Bi0 = ((H7) this.R).r;
                StringBuilder sbB = AbstractC2868ab2.b("AGENTIC narration dropped why=", (String) obj, " round=");
                sbB.append(this.Q);
                interfaceC0139Bi0.k(sbB.toString());
                return UG2.a;
            case 1:
                Boolean boolI = N83.i((C0751Hf0) obj, this.Q);
                ((C5766lQ1) this.R).O = boolI;
                return Boolean.valueOf(boolI != null ? boolI.booleanValue() : false);
            case 2:
                QU1 qu1 = (QU1) obj;
                long jLongValue = ((Number) ((InterfaceC2232Vl2) this.R).getValue()).longValue();
                float f = 1.0f;
                if (jLongValue >= 0) {
                    float f2 = jLongValue;
                    int i = this.Q;
                    if (i < 1) {
                        i = 1;
                    }
                    float f3 = f2 / i;
                    if (f3 < 0.0f) {
                        f = 0.0f;
                    } else if (f3 <= 1.0f) {
                        f = f3;
                    }
                }
                qu1.b(f);
                return UG2.a;
            case 3:
                C4420gO1 c4420gO1 = (C4420gO1) obj;
                ((C7230qt0) this.R).Y = c4420gO1;
                if (((C7230qt0) this.R).X.get() != this.Q || ((C7230qt0) this.R).Z) {
                    c4420gO1.d();
                }
                return UG2.a;
            case 4:
                C2797aK0 c2797aK0 = (C2797aK0) obj;
                C8471vX c8471vX = ((DJ0) this.R).a;
                AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
                E03.f(abstractC0133Bg2B, E03.c(abstractC0133Bg2B), abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null);
                for (int i2 = 0; i2 < c8471vX.a; i2++) {
                    int i3 = this.Q + i2;
                    c2797aK0.getClass();
                    long j = AbstractC3600dK0.a;
                    C3332cK0 c3332cK0 = c2797aK0.b;
                    C2231Vl1 c2231Vl1 = c3332cK0.c;
                    if (c2231Vl1 != null) {
                        c2797aK0.a.add(new C6010mK1(c2231Vl1, i3, j, c3332cK0.b));
                    }
                }
                return UG2.a;
            case 5:
                C2797aK0 c2797aK1 = (C2797aK0) obj;
                C8471vX c8471vX2 = ((C9224yK0) this.R).a;
                AbstractC0133Bg2 abstractC0133Bg2B2 = E03.b();
                E03.f(abstractC0133Bg2B2, E03.c(abstractC0133Bg2B2), abstractC0133Bg2B2 != null ? abstractC0133Bg2B2.f() : null);
                for (int i4 = 0; i4 < c8471vX2.a; i4++) {
                    int i5 = this.Q + i4;
                    c2797aK1.getClass();
                    long j2 = AbstractC3600dK0.a;
                    C3332cK0 c3332cK1 = c2797aK1.b;
                    C2231Vl1 c2231Vl2 = c3332cK1.c;
                    if (c2231Vl2 != null) {
                        c2797aK1.a.add(new C6010mK1(c2231Vl2, i5, j2, c3332cK1.b));
                    }
                }
                return UG2.a;
            case 6:
                int iIntValue = ((Number) obj).intValue();
                int i6 = iIntValue + 1;
                int iJ = ((FT0) this.R).j(this.Q, iIntValue);
                if (iJ == -1) {
                    strG = "ghar ke bahar yard me";
                } else if (iJ == 56) {
                    strG = "ghar pahunch gayi";
                } else {
                    strG = iJ >= 51 ? AbstractC1329Mu.g("ghar wali line me, ghar se ", 56 - iJ, " khaane door") : AbstractC1329Mu.g("board pe, ghar se ", 56 - iJ, " khaane door");
                }
                return AbstractC6079mb1.c(i6, "goti ", ": ", strG);
            default:
                return Boolean.valueOf(((List) obj).addAll(this.Q, (Collection) this.R));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3811e7(Object obj, int i, int i2) {
        super(1);
        this.P = i2;
        this.R = obj;
        this.Q = i;
    }
}
