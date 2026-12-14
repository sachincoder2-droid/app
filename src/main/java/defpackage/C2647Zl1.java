package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Zl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2647Zl1 extends AbstractC2439Xl1 implements Iterable, TE0 {
    public static final /* synthetic */ int b0 = 0;
    public final C8263uj2 X;
    public int Y;
    public String Z;
    public String a0;

    public C2647Zl1(AbstractC8274um1 abstractC8274um1) {
        super(abstractC8274um1);
        this.X = new C8263uj2();
    }

    @Override // defpackage.AbstractC2439Xl1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2647Zl1)) {
            return false;
        }
        if (super.equals(obj)) {
            C8263uj2 c8263uj2 = this.X;
            int iG = c8263uj2.g();
            C2647Zl1 c2647Zl1 = (C2647Zl1) obj;
            C8263uj2 c8263uj3 = c2647Zl1.X;
            if (iG == c8263uj3.g() && this.Y == c2647Zl1.Y) {
                for (AbstractC2439Xl1 abstractC2439Xl1 : Z42.d(new C2974b0(c8263uj2, 2))) {
                    if (!abstractC2439Xl1.equals(c8263uj3.d(abstractC2439Xl1.U))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.AbstractC2439Xl1
    public final C2335Wl1 f(C2231Vl1 c2231Vl1) {
        C2335Wl1 c2335Wl1F = super.f(c2231Vl1);
        ArrayList arrayList = new ArrayList();
        C2543Yl1 c2543Yl1 = new C2543Yl1(this);
        while (c2543Yl1.hasNext()) {
            C2335Wl1 c2335Wl1F2 = ((AbstractC2439Xl1) c2543Yl1.next()).f(c2231Vl1);
            if (c2335Wl1F2 != null) {
                arrayList.add(c2335Wl1F2);
            }
        }
        return (C2335Wl1) AbstractC6552oM.T(AbstractC0450Ei.A(new C2335Wl1[]{c2335Wl1F, (C2335Wl1) AbstractC6552oM.T(arrayList)}));
    }

    @Override // defpackage.AbstractC2439Xl1
    public final int hashCode() {
        int iE = this.Y;
        C8263uj2 c8263uj2 = this.X;
        int iG = c8263uj2.g();
        for (int i = 0; i < iG; i++) {
            iE = (((iE * 31) + c8263uj2.e(i)) * 31) + ((AbstractC2439Xl1) c8263uj2.h(i)).hashCode();
        }
        return iE;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2543Yl1(this);
    }

    public final AbstractC2439Xl1 j(int i, boolean z) {
        C2647Zl1 c2647Zl1;
        AbstractC2439Xl1 abstractC2439Xl1 = (AbstractC2439Xl1) this.X.d(i);
        if (abstractC2439Xl1 != null) {
            return abstractC2439Xl1;
        }
        if (!z || (c2647Zl1 = this.P) == null) {
            return null;
        }
        return c2647Zl1.j(i, true);
    }

    public final AbstractC2439Xl1 k(String str, boolean z) {
        C2647Zl1 c2647Zl1;
        Object next;
        int iHashCode = "android-app://androidx.navigation/".concat(str).hashCode();
        C8263uj2 c8263uj2 = this.X;
        AbstractC2439Xl1 abstractC2439Xl1 = (AbstractC2439Xl1) c8263uj2.d(iHashCode);
        if (abstractC2439Xl1 == null) {
            Iterator it = ((C2828aS) Z42.d(new C2974b0(c8263uj2, 2))).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AbstractC2439Xl1) next).h(str) == null);
            abstractC2439Xl1 = (AbstractC2439Xl1) next;
        }
        if (abstractC2439Xl1 != null) {
            return abstractC2439Xl1;
        }
        if (!z || (c2647Zl1 = this.P) == null || str == null || AbstractC8011tn2.o(str)) {
            return null;
        }
        return c2647Zl1.k(str, true);
    }

    public final C2335Wl1 l(C2231Vl1 c2231Vl1) {
        return super.f(c2231Vl1);
    }

    @Override // defpackage.AbstractC2439Xl1
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str = this.a0;
        AbstractC2439Xl1 abstractC2439Xl1K = (str == null || AbstractC8011tn2.o(str)) ? null : k(str, true);
        if (abstractC2439Xl1K == null) {
            abstractC2439Xl1K = j(this.Y, true);
        }
        sb.append(" startDestination=");
        if (abstractC2439Xl1K == null) {
            String str2 = this.a0;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = this.Z;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(this.Y));
                }
            }
        } else {
            sb.append("{");
            sb.append(abstractC2439Xl1K.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}
