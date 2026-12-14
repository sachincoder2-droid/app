package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: ky0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5642ky0 {
    public static final C5642ky0 a = new C5642ky0();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final C0772Hk1 d = AbstractC9162y53.a();
    public static final long[] e = {30000, 90000};

    public static final Object a(Context context, String str, long j, String str2, C2296Wb2 c2296Wb2, String str3, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C5642ky0 c5642ky0 = a;
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        AbstractC5570kg3 abstractC5570kg3H = C8648wA0.h(str);
        if (abstractC5570kg3H instanceof OR1) {
            return c5642ky0.c(context, ((OR1) abstractC5570kg3H).a, c2296Wb2, str, j, str2, str3, z, interfaceC4174fU);
        }
        if (abstractC5570kg3H.equals(PR1.a)) {
            return C1966Sx0.a;
        }
        boolean z2 = abstractC5570kg3H instanceof QR1;
        C2590Yx0 c2590Yx0 = C2590Yx0.a;
        if (z2) {
            if (AbstractC2894ag3.b(((QR1) abstractC5570kg3H).a, "no_lease")) {
                return C2070Tx0.a;
            }
        } else if (!(abstractC5570kg3H instanceof SR1)) {
            if (abstractC5570kg3H instanceof RR1) {
                return C2278Vx0.a;
            }
            throw new C6288nN();
        }
        return c2590Yx0;
    }

    public static final C2296Wb2 b(C7513rx0 c7513rx0) {
        String str = c7513rx0.d;
        int i = c7513rx0.e;
        int i2 = c7513rx0.f;
        C2296Wb2 c2296Wb2 = new C2296Wb2(i, i2, "custom", str);
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        return c2296Wb2;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0115  */
    /* JADX WARN: Code duplicated, block: B:64:0x0116  */
    /* JADX WARN: Code duplicated, block: B:66:0x0119  */
    /* JADX WARN: Code duplicated, block: B:69:0x0137 A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:18:0x0089, B:21:0x0091, B:23:0x0097, B:25:0x009f, B:27:0x00a5, B:30:0x00ac, B:31:0x00b2, B:33:0x00b8, B:37:0x00c9, B:39:0x00cd, B:44:0x00d5, B:46:0x00de, B:48:0x00e2, B:54:0x00ec, B:61:0x0105, B:67:0x011a, B:69:0x0137, B:70:0x013a, B:57:0x00f4, B:60:0x00fb), top: B:76:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x013a A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #0 {all -> 0x00a9, blocks: (B:18:0x0089, B:21:0x0091, B:23:0x0097, B:25:0x009f, B:27:0x00a5, B:30:0x00ac, B:31:0x00b2, B:33:0x00b8, B:37:0x00c9, B:39:0x00cd, B:44:0x00d5, B:46:0x00de, B:48:0x00e2, B:54:0x00ec, B:61:0x0105, B:67:0x011a, B:69:0x0137, B:70:0x013a, B:57:0x00f4, B:60:0x00fb), top: B:76:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(Context context, byte[] bArr, C2296Wb2 c2296Wb2, String str, long j, String str2, String str3, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C5374jy0 c5374jy0;
        Context context2;
        C2296Wb2 c2296Wb3;
        String str4;
        String str5;
        String str6;
        C0772Hk1 c0772Hk1;
        boolean z2;
        byte[] bArr2;
        long j2;
        byte[] bArrD;
        String strO;
        Object c1862Rx0;
        Object next;
        if (interfaceC4174fU instanceof C5374jy0) {
            c5374jy0 = (C5374jy0) interfaceC4174fU;
            int i = c5374jy0.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5374jy0.c0 = i - Integer.MIN_VALUE;
            } else {
                c5374jy0 = new C5374jy0(this, interfaceC4174fU);
            }
        } else {
            c5374jy0 = new C5374jy0(this, interfaceC4174fU);
        }
        Object obj = c5374jy0.a0;
        XU xu = XU.O;
        int i2 = c5374jy0.c0;
        if (i2 == 0) {
            Gg3.i(obj);
            context2 = context;
            c5374jy0.R = context2;
            c5374jy0.S = bArr;
            c2296Wb3 = c2296Wb2;
            c5374jy0.T = c2296Wb3;
            str4 = str;
            c5374jy0.U = str4;
            str5 = str2;
            c5374jy0.V = str5;
            str6 = str3;
            c5374jy0.W = str6;
            c0772Hk1 = d;
            c5374jy0.X = c0772Hk1;
            c5374jy0.Y = j;
            z2 = z;
            c5374jy0.Z = z2;
            c5374jy0.c0 = 1;
            if (c0772Hk1.d(c5374jy0, null) == xu) {
                return xu;
            }
            bArr2 = bArr;
            j2 = j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = c5374jy0.Z;
            j2 = c5374jy0.Y;
            C0772Hk1 c0772Hk2 = c5374jy0.X;
            String str7 = c5374jy0.W;
            str5 = c5374jy0.V;
            String str8 = c5374jy0.U;
            C2296Wb2 c2296Wb4 = c5374jy0.T;
            bArr2 = c5374jy0.S;
            Context context3 = c5374jy0.R;
            Gg3.i(obj);
            context2 = context3;
            z2 = z3;
            c0772Hk1 = c0772Hk2;
            c2296Wb3 = c2296Wb4;
            str6 = str7;
            str4 = str8;
        }
        try {
            C8853wx0 c8853wx0I = AbstractC9121xx0.i(context2);
            String str9 = "";
            if (z2 || str4.length() <= 0 || !c8853wx0I.c.contains(str4)) {
                if (c2296Wb3 == null || c2296Wb3.c <= 0 || c2296Wb3.d <= 0) {
                    c2296Wb3 = null;
                }
                Object c2486Xx0 = C2174Ux0.a;
                if (c2296Wb3 != null) {
                    bArrD = AbstractC3157bf3.d(bArr2, c2296Wb3);
                    if (bArrD != null) {
                        String str10 = c2296Wb3.b;
                        int i3 = c2296Wb3.c;
                        int i4 = c2296Wb3.d;
                        if (AbstractC6310nS1.c.e(str6)) {
                            str6 = null;
                        }
                        if (str6 == null) {
                            str6 = "";
                        }
                        strO = C7191qj1.O(context2, str5, bArrD, new C7246qx0(str5, str10, i3, i4, "relay", str4, str6, j2));
                        if (strO == null) {
                            c1862Rx0 = C2382Wx0.a;
                        } else {
                            c2486Xx0 = new C2486Xx0(strO);
                        }
                    }
                } else {
                    C5911ly1 c5911ly1A = AbstractC3157bf3.a(bArr2);
                    if (c5911ly1A != null) {
                        bArrD = (byte[]) c5911ly1A.O;
                        c2296Wb3 = (C2296Wb2) c5911ly1A.P;
                        String str11 = c2296Wb3.b;
                        int i5 = c2296Wb3.c;
                        int i6 = c2296Wb3.d;
                        if (AbstractC6310nS1.c.e(str6)) {
                            str6 = null;
                        }
                        if (str6 == null) {
                            str6 = "";
                        }
                        strO = C7191qj1.O(context2, str5, bArrD, new C7246qx0(str5, str11, i5, i6, "relay", str4, str6, j2));
                        if (strO == null) {
                            c1862Rx0 = C2382Wx0.a;
                        } else {
                            c2486Xx0 = new C2486Xx0(strO);
                        }
                    }
                }
                c1862Rx0 = c2486Xx0;
            } else {
                if (str6.length() > 0) {
                    AbstractC9121xx0.b(context2, str6);
                }
                Iterator it = c8853wx0I.a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC2894ag3.b(((C8585vx0) next).j, str4));
                C8585vx0 c8585vx0 = (C8585vx0) next;
                String str12 = c8585vx0 != null ? c8585vx0.b : null;
                if (str12 != null) {
                    str9 = str12;
                }
                c1862Rx0 = new C1862Rx0(str9);
            }
            return c1862Rx0;
        } finally {
            c0772Hk1.f(null);
        }
    }
}
