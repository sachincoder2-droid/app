package defpackage;

import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: wG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8671wG extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8671wG(Object obj, boolean z, int i) {
        super(2);
        this.P = i;
        this.R = obj;
        this.Q = z;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe A[LOOP:0: B:33:0x00cb->B:44:0x00fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x013e A[LOOP:2: B:49:0x0108->B:60:0x013e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0140  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0140 A[SYNTHETIC] */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Object next;
        String str;
        C5911ly1 c5911ly1;
        String str2;
        Object next2;
        String str3;
        String str4;
        UG2 ug2 = UG2.a;
        boolean z = this.Q;
        Object obj3 = this.R;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(-628379342);
                    if (z) {
                        AbstractC5307jh3.y(0, c7639sQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj3;
                    if (interfaceC0555Fi0 != null) {
                        interfaceC0555Fi0.j(c7639sQ, 0);
                    }
                }
                return ug2;
            case 1:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                long j = ((C1935Sp1) obj2).a;
                C0637Gc2 c0637Gc2 = C0637Gc2.a;
                interfaceC2990b30.G(((C0117Bc2) obj3).a(z, true), interfaceC2990b30.C(C0637Gc2.b) / 2.0f, (120 & 4) != 0 ? interfaceC2990b30.b0() : j, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                return ug2;
            case 2:
                int iM = AbstractC5868ln2.M((CharSequence) obj, (char[]) obj3, ((Number) obj2).intValue(), z);
                if (iM < 0) {
                    return null;
                }
                return new C5911ly1(Integer.valueOf(iM), 1);
            case 3:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Number) obj2).intValue();
                List list = (List) obj3;
                boolean z2 = this.Q;
                if (z2 || list.size() != 1) {
                    int i = iIntValue >= 0 ? iIntValue : 0;
                    ZB0 zb0 = new ZB0(i, charSequence.length(), 1);
                    boolean z3 = charSequence instanceof String;
                    int i2 = zb0.Q;
                    int i3 = zb0.P;
                    if (z3) {
                        if ((i2 <= 0 || i > i3) && (i2 >= 0 || i3 > i)) {
                            c5911ly1 = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        c5911ly1 = new C5911ly1(Integer.valueOf(i), str3);
                                    } else if (i != i3) {
                                        i += i2;
                                    } else {
                                        c5911ly1 = null;
                                    }
                                } while (!AbstractC8011tn2.p(0, i, str4.length(), str4, (String) charSequence, z2));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    c5911ly1 = new C5911ly1(Integer.valueOf(i), str3);
                                } else if (i != i3) {
                                    i += i2;
                                } else {
                                    c5911ly1 = null;
                                }
                            }
                        }
                    } else if ((i2 <= 0 || i > i3) && (i2 >= 0 || i3 > i)) {
                        c5911ly1 = null;
                    } else {
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    c5911ly1 = new C5911ly1(Integer.valueOf(i), str);
                                } else if (i != i3) {
                                    i += i2;
                                } else {
                                    c5911ly1 = null;
                                }
                            } while (!AbstractC5868ln2.W(str2, 0, charSequence, i, str2.length(), z2));
                            str = (String) next;
                            if (str != null) {
                                c5911ly1 = new C5911ly1(Integer.valueOf(i), str);
                            } else if (i != i3) {
                                i += i2;
                            } else {
                                c5911ly1 = null;
                            }
                        }
                    }
                } else {
                    String str5 = (String) AbstractC6552oM.f0(list);
                    int iL = AbstractC5868ln2.L(charSequence, str5, iIntValue, false, 4);
                    if (iL < 0) {
                        c5911ly1 = null;
                    } else {
                        c5911ly1 = new C5911ly1(Integer.valueOf(iL), str5);
                    }
                }
                if (c5911ly1 != null) {
                    return new C5911ly1(c5911ly1.O, Integer.valueOf(((String) c5911ly1.P).length()));
                }
                return null;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj3;
                    DA2.b(AbstractC5952m63.h(z ? R.plurals.shell_yaad_wipe_body_last : R.plurals.shell_yaad_wipe_body, Qg3.f(interfaceC6123mk1), new Object[]{String.valueOf(((Number) interfaceC6123mk1.getValue()).intValue())}, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8671wG(boolean z, Object obj, int i) {
        super(2);
        this.P = i;
        this.Q = z;
        this.R = obj;
    }
}
