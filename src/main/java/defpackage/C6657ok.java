package defpackage;

import android.content.Context;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6657ok extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public ST2 T;
    public InterfaceC0460Ek1 U;
    public C9424z42 V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ ST2 Y;
    public final /* synthetic */ C2017Tk Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ Context b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6657ok(ST2 st2, C2017Tk c2017Tk, String str, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = st2;
        this.Z = c2017Tk;
        this.a0 = str;
        this.b0 = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6657ok) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6657ok c6657ok = new C6657ok(this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
        c6657ok.X = obj;
        return c6657ok;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x017e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0194 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [z42] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        WU wu;
        C4515gk c4515gkF;
        ST2 st2;
        Context context;
        C2017Tk c2017Tk;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Object objA;
        C9424z42 c9424z42;
        InterfaceC8620w42 interfaceC8620w42;
        XU xu = XU.O;
        ?? r2 = this.W;
        ?? r3 = 4;
        r3 = 4;
        ?? r4 = 3;
        try {
            try {
                try {
                    try {
                        if (r2 != 0) {
                            if (r2 == 1) {
                                wu = (WU) this.X;
                                Gg3.i(obj);
                            } else if (r2 == 2) {
                                InterfaceC0460Ek1 interfaceC0460Ek2 = this.U;
                                st2 = this.T;
                                c2017Tk = (C2017Tk) this.S;
                                context = (Context) this.X;
                                Gg3.i(obj);
                                interfaceC0460Ek1 = interfaceC0460Ek2;
                                InterfaceC0460Ek1 interfaceC0460Ek3 = interfaceC0460Ek1;
                                C9424z42 c9424z43 = C7728sk.d;
                                this.X = context;
                                this.S = c2017Tk;
                                this.T = st2;
                                this.U = interfaceC0460Ek3;
                                this.V = c9424z43;
                                this.W = 3;
                                objA = c9424z43.a(this);
                                c9424z42 = c9424z43;
                                r4 = interfaceC0460Ek3;
                                if (objA == xu) {
                                    return xu;
                                }
                                ?? r5 = r4;
                                C7728sk c7728sk = C7728sk.a;
                                this.X = r5;
                                this.S = c9424z42;
                                this.T = null;
                                this.U = null;
                                this.V = null;
                                this.W = 4;
                                interfaceC8620w42 = c9424z42;
                                r3 = r5;
                                if (C7728sk.a(context, c2017Tk, st2, this) == xu) {
                                    return xu;
                                }
                            } else if (r2 == 3) {
                                C9424z42 c9424z44 = this.V;
                                InterfaceC0460Ek1 interfaceC0460Ek4 = this.U;
                                st2 = this.T;
                                c2017Tk = (C2017Tk) this.S;
                                context = (Context) this.X;
                                Gg3.i(obj);
                                c9424z42 = c9424z44;
                                r4 = interfaceC0460Ek4;
                                ?? r6 = r4;
                                C7728sk c7728sk2 = C7728sk.a;
                                this.X = r6;
                                this.S = c9424z42;
                                this.T = null;
                                this.U = null;
                                this.V = null;
                                this.W = 4;
                                interfaceC8620w42 = c9424z42;
                                r3 = r6;
                                if (C7728sk.a(context, c2017Tk, st2, this) == xu) {
                                    return xu;
                                }
                            } else {
                                if (r2 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                InterfaceC8620w42 interfaceC8620w43 = (InterfaceC8620w42) this.S;
                                InterfaceC0460Ek1 interfaceC0460Ek5 = (InterfaceC0460Ek1) this.X;
                                Gg3.i(obj);
                                interfaceC8620w42 = interfaceC8620w43;
                                r3 = interfaceC0460Ek5;
                            }
                            r2 = (C9424z42) interfaceC8620w42;
                            r2.c();
                            ((C0772Hk1) r3).f(null);
                            nu1 = UG2.a;
                            OU1.a(nu1);
                            return UG2.a;
                        }
                        Gg3.i(obj);
                        wu = (WU) this.X;
                        C5050ik c5050ik = C7728sk.f;
                        String str = this.Y.a;
                        synchronized (c5050ik) {
                            ArrayList arrayList = (ArrayList) c5050ik.a.get(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT));
                            c4515gkF = arrayList != null ? C5050ik.f(arrayList) : null;
                        }
                        if (c4515gkF == null) {
                            return UG2.a;
                        }
                        boolean zO = this.Z.o();
                        long j = zO ? 8000L : 60000L;
                        long j2 = this.Z.c(this.Y.a).a;
                        long j3 = AbstractC9316yf3.j(Math.max(Math.min(c4515gkF.c + 7000, c4515gkF.b + 30000), j2 > 0 ? j2 + j : 0L) - System.currentTimeMillis(), 0L, 180000L);
                        if (j3 > 8000) {
                            File file = AbstractC3806e6.a;
                            C7728sk c7728sk3 = C7728sk.a;
                            String str2 = zO ? "SUPPORT" : "AUTOREPLY";
                            AbstractC3806e6.c(str2 + " waiting ms=" + j3 + " msgs=" + c4515gkF.a.size());
                        }
                        this.X = wu;
                        this.W = 1;
                        if (R03.b(j3, this) == xu) {
                            return xu;
                        }
                        SD0 sd0 = (SD0) wu.i().N(Rg3.X);
                        HashMap map = C7728sk.g;
                        String str3 = this.a0;
                        synchronized (map) {
                            if (map.get(str3) == sd0) {
                                map.remove(str3);
                            }
                        }
                        String str4 = this.a0;
                        Context context2 = this.b0;
                        C2017Tk c2017Tk2 = this.Z;
                        st2 = this.Y;
                        InterfaceC0460Ek1 interfaceC0460Ek6 = C7728sk.e[(str4.hashCode() & Reader.READ_DONE) % 32];
                        this.X = context2;
                        this.S = c2017Tk2;
                        this.T = st2;
                        this.U = interfaceC0460Ek6;
                        this.W = 2;
                        C0772Hk1 c0772Hk1 = (C0772Hk1) interfaceC0460Ek6;
                        if (c0772Hk1.d(this, null) == xu) {
                            return xu;
                        }
                        context = context2;
                        c2017Tk = c2017Tk2;
                        interfaceC0460Ek1 = c0772Hk1;
                        InterfaceC0460Ek1 interfaceC0460Ek7 = interfaceC0460Ek1;
                        C9424z42 c9424z45 = C7728sk.d;
                        this.X = context;
                        this.S = c2017Tk;
                        this.T = st2;
                        this.U = interfaceC0460Ek7;
                        this.V = c9424z45;
                        this.W = 3;
                        objA = c9424z45.a(this);
                        c9424z42 = c9424z45;
                        r4 = interfaceC0460Ek7;
                        if (objA == xu) {
                            return xu;
                        }
                        ?? r7 = r4;
                        C7728sk c7728sk4 = C7728sk.a;
                        this.X = r7;
                        this.S = c9424z42;
                        this.T = null;
                        this.U = null;
                        this.V = null;
                        this.W = 4;
                        interfaceC8620w42 = c9424z42;
                        r3 = r7;
                        if (C7728sk.a(context, c2017Tk, st2, this) == xu) {
                            return xu;
                        }
                        r2 = (C9424z42) interfaceC8620w42;
                        r2.c();
                        ((C0772Hk1) r3).f(null);
                        nu1 = UG2.a;
                        OU1.a(nu1);
                        return UG2.a;
                    } catch (Throwable th) {
                        th = th;
                        r4 = r3;
                        ((C0772Hk1) r4).f(null);
                        throw th;
                    }
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
            } catch (Throwable th3) {
                ((C9424z42) r2).c();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            ((C0772Hk1) r4).f(null);
            throw th;
        }
    }
}
