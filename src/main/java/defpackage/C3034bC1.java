package defpackage;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: bC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3034bC1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C3724dn S;
    public Object T;
    public C9229yL1 U;
    public C9229yL1 V;
    public int W;
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Context a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ EnumC4104fC1 c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ InterfaceC2232Vl2 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3034bC1(Context context, String str, EnumC4104fC1 enumC4104fC1, boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.a0 = context;
        this.b0 = str;
        this.c0 = enumC4104fC1;
        this.d0 = z;
        this.e0 = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3034bC1) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3034bC1 c3034bC1 = new C3034bC1(this.a0, this.b0, this.c0, this.d0, (InterfaceC6123mk1) this.e0, interfaceC4174fU);
        c3034bC1.Z = obj;
        return c3034bC1;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x011a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0127 A[Catch: CancellationException -> 0x0040, all -> 0x0143, TryCatch #1 {CancellationException -> 0x0040, blocks: (B:7:0x0028, B:53:0x0123, B:55:0x0127, B:57:0x0138, B:59:0x013c, B:16:0x005b, B:25:0x00a5, B:26:0x00ac, B:27:0x00b2, B:28:0x00b8, B:29:0x00ba, B:30:0x00c0, B:32:0x00c6, B:40:0x00dd, B:42:0x00e1, B:44:0x00e5, B:46:0x00e9, B:48:0x00ed, B:21:0x0088), top: B:99:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0138 A[Catch: CancellationException -> 0x0040, all -> 0x0143, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0040, blocks: (B:7:0x0028, B:53:0x0123, B:55:0x0127, B:57:0x0138, B:59:0x013c, B:16:0x005b, B:25:0x00a5, B:26:0x00ac, B:27:0x00b2, B:28:0x00b8, B:29:0x00ba, B:30:0x00c0, B:32:0x00c6, B:40:0x00dd, B:42:0x00e1, B:44:0x00e5, B:46:0x00e9, B:48:0x00ed, B:21:0x0088), top: B:99:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cc  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C9229yL1 c9229yL1;
        C3724dn c3724dnA;
        int size;
        C9229yL1 c9229yL2;
        C9229yL1 c9229yL3;
        int size2;
        Object objA;
        C9229yL1 c9229yL4;
        C3724dn c3724dn;
        int i;
        List listC;
        C3724dn c3724dn2;
        V50 v50;
        C3724dn c3724dn3;
        Object objH;
        C3724dn c3724dn4;
        C9229yL1 c9229yL5;
        C5911ly1 c5911ly1;
        C5911ly1 c5911ly2;
        String str;
        C8486va2 c8486va2;
        XU xu = XU.O;
        int i2 = this.Y;
        V50 v51 = V50.O;
        boolean z = this.d0;
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.e0;
        String str2 = this.b0;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    size = this.X;
                    int i3 = this.W;
                    C9229yL1 c9229yL6 = this.U;
                    C9229yL1 c9229yL7 = (C9229yL1) this.T;
                    C3724dn c3724dn5 = this.S;
                    C9229yL1 c9229yL8 = (C9229yL1) this.Z;
                    try {
                        Gg3.i(obj);
                        c9229yL4 = c9229yL8;
                        c3724dn = c3724dn5;
                        c9229yL2 = c9229yL7;
                        i = i3;
                        objA = obj;
                        size = size;
                        c9229yL1 = c9229yL6;
                        try {
                            List list = (List) objA;
                            size2 = list.size();
                            try {
                                C2129Um c2129Um = C2129Um.a;
                                c3724dnA = C2129Um.a(str2, list);
                                try {
                                    GB2 gb2 = (GB2) interfaceC2232Vl2.getValue();
                                    try {
                                        listC = C2129Um.c(list, str2, this.c0.O, gb2);
                                        size = listC.size();
                                        if (z) {
                                            try {
                                                c3724dn2 = (C3724dn) AbstractC6552oM.K(listC);
                                                if (c3724dn2 == null) {
                                                    c3724dn2 = c3724dnA;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                z = z;
                                                interfaceC2232Vl2 = interfaceC2232Vl2;
                                                str2 = str2;
                                                size = size;
                                                c9229yL3 = c9229yL4;
                                            }
                                        } else {
                                            c3724dn2 = c3724dnA;
                                        }
                                        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                                        z = z;
                                        try {
                                            interfaceC2232Vl2 = interfaceC2232Vl2;
                                            try {
                                                str2 = str2;
                                                try {
                                                    v50 = v51;
                                                    try {
                                                        c3724dn3 = c3724dn2;
                                                        C2766aC1 c2766aC1 = new C2766aC1(list, this.b0, this.c0, gb2, this.a0, null);
                                                        this.Z = c9229yL4;
                                                        this.S = c3724dnA;
                                                        this.T = c3724dn3;
                                                        this.U = c9229yL2;
                                                        this.V = c9229yL1;
                                                        this.W = size2;
                                                        this.X = size;
                                                        this.Y = 2;
                                                        objH = AbstractC5030if3.h(executorC8203uX, c2766aC1, this);
                                                        if (objH == xu) {
                                                            return xu;
                                                        }
                                                        size2 = size2;
                                                        c9229yL2 = c9229yL2;
                                                        c9229yL3 = c9229yL4;
                                                        c3724dn4 = c3724dn3;
                                                        c9229yL5 = c9229yL1;
                                                        size = size;
                                                        c8486va2 = (C8486va2) objH;
                                                        if (c8486va2 != null) {
                                                            c5911ly1 = new C5911ly1(c8486va2.a, c8486va2.b);
                                                            v51 = v50;
                                                        } else {
                                                            v51 = v50;
                                                            c5911ly1 = new C5911ly1(c3724dn4, v51);
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        v51 = v50;
                                                        size = size;
                                                        c9229yL3 = c9229yL4;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                str2 = str2;
                                                size = size;
                                                c9229yL3 = c9229yL4;
                                                File file = AbstractC3806e6.a;
                                                AbstractC3806e6.c("AVATAR home resolve failed " + th.getClass().getSimpleName() + " -> orb");
                                                c5911ly1 = new C5911ly1(c3724dnA, v51);
                                                c9229yL5 = c9229yL2;
                                                c9229yL5.setValue(c5911ly1);
                                                c5911ly2 = (C5911ly1) c9229yL3.P.getValue();
                                                if (c5911ly2 == null) {
                                                    c5911ly2 = new C5911ly1(c3724dnA, v51);
                                                }
                                                C3724dn c3724dn6 = (C3724dn) c5911ly2.O;
                                                Set set = (Set) c5911ly2.P;
                                                File file2 = AbstractC3806e6.a;
                                                if (AbstractC8011tn2.o(str2)) {
                                                    str = "(default)";
                                                } else {
                                                    str = str2;
                                                }
                                                String str3 = c3724dn6.a;
                                                boolean zE = AbstractC7740sn.e(set);
                                                int size3 = set.size();
                                                String lowerCase = ((GB2) interfaceC2232Vl2.getValue()).name().toLowerCase(Locale.ROOT);
                                                StringBuilder sb = new StringBuilder("AVATAR home resolve wanted=");
                                                sb.append((Object) str);
                                                sb.append(" shown=");
                                                sb.append(str3);
                                                sb.append(" usable=");
                                                sb.append(zE);
                                                sb.append(" clips=");
                                                sb.append(size3);
                                                sb.append(" catalog=");
                                                AbstractC0094Ax.s(size2, " tier=", lowerCase, " freeOnly=", sb);
                                                sb.append(z);
                                                sb.append(" candidates=");
                                                sb.append(size);
                                                AbstractC3806e6.c(sb.toString());
                                                return UG2.a;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            interfaceC2232Vl2 = interfaceC2232Vl2;
                                            str2 = str2;
                                            size = size;
                                            c9229yL3 = c9229yL4;
                                            File file3 = AbstractC3806e6.a;
                                            AbstractC3806e6.c("AVATAR home resolve failed " + th.getClass().getSimpleName() + " -> orb");
                                            c5911ly1 = new C5911ly1(c3724dnA, v51);
                                            c9229yL5 = c9229yL2;
                                            c9229yL5.setValue(c5911ly1);
                                            c5911ly2 = (C5911ly1) c9229yL3.P.getValue();
                                            if (c5911ly2 == null) {
                                                c5911ly2 = new C5911ly1(c3724dnA, v51);
                                            }
                                            C3724dn c3724dn7 = (C3724dn) c5911ly2.O;
                                            Set set2 = (Set) c5911ly2.P;
                                            File file4 = AbstractC3806e6.a;
                                            if (AbstractC8011tn2.o(str2)) {
                                                str = "(default)";
                                            } else {
                                                str = str2;
                                            }
                                            String str4 = c3724dn7.a;
                                            boolean zE2 = AbstractC7740sn.e(set2);
                                            int size4 = set2.size();
                                            String lowerCase2 = ((GB2) interfaceC2232Vl2.getValue()).name().toLowerCase(Locale.ROOT);
                                            StringBuilder sb2 = new StringBuilder("AVATAR home resolve wanted=");
                                            sb2.append((Object) str);
                                            sb2.append(" shown=");
                                            sb2.append(str4);
                                            sb2.append(" usable=");
                                            sb2.append(zE2);
                                            sb2.append(" clips=");
                                            sb2.append(size4);
                                            sb2.append(" catalog=");
                                            AbstractC0094Ax.s(size2, " tier=", lowerCase2, " freeOnly=", sb2);
                                            sb2.append(z);
                                            sb2.append(" candidates=");
                                            sb2.append(size);
                                            AbstractC3806e6.c(sb2.toString());
                                            return UG2.a;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        z = z;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    z = z;
                                    interfaceC2232Vl2 = interfaceC2232Vl2;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                size2 = size2;
                                c3724dnA = c3724dn;
                                c9229yL3 = c9229yL4;
                                File file5 = AbstractC3806e6.a;
                                AbstractC3806e6.c("AVATAR home resolve failed " + th.getClass().getSimpleName() + " -> orb");
                                c5911ly1 = new C5911ly1(c3724dnA, v51);
                                c9229yL5 = c9229yL2;
                                c9229yL5.setValue(c5911ly1);
                                c5911ly2 = (C5911ly1) c9229yL3.P.getValue();
                                if (c5911ly2 == null) {
                                    c5911ly2 = new C5911ly1(c3724dnA, v51);
                                }
                                C3724dn c3724dn8 = (C3724dn) c5911ly2.O;
                                Set set3 = (Set) c5911ly2.P;
                                File file6 = AbstractC3806e6.a;
                                if (AbstractC8011tn2.o(str2)) {
                                    str = "(default)";
                                } else {
                                    str = str2;
                                }
                                String str5 = c3724dn8.a;
                                boolean zE3 = AbstractC7740sn.e(set3);
                                int size5 = set3.size();
                                String lowerCase3 = ((GB2) interfaceC2232Vl2.getValue()).name().toLowerCase(Locale.ROOT);
                                StringBuilder sb3 = new StringBuilder("AVATAR home resolve wanted=");
                                sb3.append((Object) str);
                                sb3.append(" shown=");
                                sb3.append(str5);
                                sb3.append(" usable=");
                                sb3.append(zE3);
                                sb3.append(" clips=");
                                sb3.append(size5);
                                sb3.append(" catalog=");
                                AbstractC0094Ax.s(size2, " tier=", lowerCase3, " freeOnly=", sb3);
                                sb3.append(z);
                                sb3.append(" candidates=");
                                sb3.append(size);
                                AbstractC3806e6.c(sb3.toString());
                                return UG2.a;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            size2 = i;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        z = z;
                        interfaceC2232Vl2 = interfaceC2232Vl2;
                        size2 = i3;
                        str2 = str2;
                        c9229yL2 = c9229yL7;
                        c3724dnA = c3724dn5;
                        c9229yL3 = c9229yL8;
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    size = this.X;
                    size2 = this.W;
                    c9229yL5 = this.V;
                    c9229yL2 = this.U;
                    c3724dn4 = (C3724dn) this.T;
                    c3724dnA = this.S;
                    c9229yL3 = (C9229yL1) this.Z;
                    try {
                        Gg3.i(obj);
                        v50 = v51;
                        z = z;
                        interfaceC2232Vl2 = interfaceC2232Vl2;
                        str2 = str2;
                        objH = obj;
                        try {
                            c8486va2 = (C8486va2) objH;
                            if (c8486va2 != null) {
                                c5911ly1 = new C5911ly1(c8486va2.a, c8486va2.b);
                                v51 = v50;
                            } else {
                                v51 = v50;
                                try {
                                    c5911ly1 = new C5911ly1(c3724dn4, v51);
                                } catch (Throwable th11) {
                                    th = th11;
                                    File file7 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("AVATAR home resolve failed " + th.getClass().getSimpleName() + " -> orb");
                                    c5911ly1 = new C5911ly1(c3724dnA, v51);
                                    c9229yL5 = c9229yL2;
                                }
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            v51 = v50;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        z = z;
                        interfaceC2232Vl2 = interfaceC2232Vl2;
                        str2 = str2;
                    }
                }
                File file8 = AbstractC3806e6.a;
                AbstractC3806e6.c("AVATAR home resolve failed " + th.getClass().getSimpleName() + " -> orb");
                c5911ly1 = new C5911ly1(c3724dnA, v51);
                c9229yL5 = c9229yL2;
            } else {
                Gg3.i(obj);
                c9229yL1 = (C9229yL1) this.Z;
                c3724dnA = (C3724dn) AbstractC6552oM.I(C2129Um.b);
                size = 0;
                try {
                    C3456cn c3456cn = C3456cn.a;
                    Context context = this.a0;
                    this.Z = c9229yL1;
                    this.S = c3724dnA;
                    this.T = c9229yL1;
                    this.U = c9229yL1;
                    this.W = 0;
                    this.X = 0;
                    this.Y = 1;
                    objA = c3456cn.a(context, this);
                    if (objA == xu) {
                        return xu;
                    }
                    c9229yL2 = c9229yL1;
                    c9229yL4 = c9229yL2;
                    c3724dn = c3724dnA;
                    i = 0;
                    List list2 = (List) objA;
                    size2 = list2.size();
                    C2129Um c2129Um2 = C2129Um.a;
                    c3724dnA = C2129Um.a(str2, list2);
                    GB2 gb3 = (GB2) interfaceC2232Vl2.getValue();
                    listC = C2129Um.c(list2, str2, this.c0.O, gb3);
                    size = listC.size();
                    if (z) {
                        c3724dn2 = (C3724dn) AbstractC6552oM.K(listC);
                        if (c3724dn2 == null) {
                            c3724dn2 = c3724dnA;
                        }
                    } else {
                        c3724dn2 = c3724dnA;
                    }
                    ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                    z = z;
                    interfaceC2232Vl2 = interfaceC2232Vl2;
                    str2 = str2;
                    v50 = v51;
                    c3724dn3 = c3724dn2;
                    C2766aC1 c2766aC2 = new C2766aC1(list2, this.b0, this.c0, gb3, this.a0, null);
                    this.Z = c9229yL4;
                    this.S = c3724dnA;
                    this.T = c3724dn3;
                    this.U = c9229yL2;
                    this.V = c9229yL1;
                    this.W = size2;
                    this.X = size;
                    this.Y = 2;
                    objH = AbstractC5030if3.h(executorC8203uX2, c2766aC2, this);
                    if (objH == xu) {
                        return xu;
                    }
                    size2 = size2;
                    c9229yL2 = c9229yL2;
                    c9229yL3 = c9229yL4;
                    c3724dn4 = c3724dn3;
                    c9229yL5 = c9229yL1;
                    size = size;
                    c8486va2 = (C8486va2) objH;
                    if (c8486va2 != null) {
                        c5911ly1 = new C5911ly1(c8486va2.a, c8486va2.b);
                        v51 = v50;
                    } else {
                        v51 = v50;
                        c5911ly1 = new C5911ly1(c3724dn4, v51);
                    }
                } catch (Throwable th14) {
                    th = th14;
                    z = z;
                    interfaceC2232Vl2 = interfaceC2232Vl2;
                    str2 = str2;
                    c9229yL2 = c9229yL1;
                    c9229yL3 = c9229yL2;
                    size = 0;
                    size2 = 0;
                }
            }
            c9229yL5.setValue(c5911ly1);
            c5911ly2 = (C5911ly1) c9229yL3.P.getValue();
            if (c5911ly2 == null) {
                c5911ly2 = new C5911ly1(c3724dnA, v51);
            }
            C3724dn c3724dn9 = (C3724dn) c5911ly2.O;
            Set set4 = (Set) c5911ly2.P;
            File file9 = AbstractC3806e6.a;
            if (AbstractC8011tn2.o(str2)) {
                str = "(default)";
            } else {
                str = str2;
            }
            String str6 = c3724dn9.a;
            boolean zE4 = AbstractC7740sn.e(set4);
            int size6 = set4.size();
            String lowerCase4 = ((GB2) interfaceC2232Vl2.getValue()).name().toLowerCase(Locale.ROOT);
            StringBuilder sb4 = new StringBuilder("AVATAR home resolve wanted=");
            sb4.append((Object) str);
            sb4.append(" shown=");
            sb4.append(str6);
            sb4.append(" usable=");
            sb4.append(zE4);
            sb4.append(" clips=");
            sb4.append(size6);
            sb4.append(" catalog=");
            AbstractC0094Ax.s(size2, " tier=", lowerCase4, " freeOnly=", sb4);
            sb4.append(z);
            sb4.append(" candidates=");
            sb4.append(size);
            AbstractC3806e6.c(sb4.toString());
            return UG2.a;
        } catch (CancellationException e) {
            throw e;
        }
    }
}
