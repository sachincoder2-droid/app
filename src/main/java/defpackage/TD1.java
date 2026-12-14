package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import java.security.MessageDigest;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class TD1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public Context T;
    public String U;
    public int V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TD1(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.W = context;
        this.X = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TD1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new TD1(interfaceC4174fU, this.W, this.X);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C0772Hk1 c0772Hk1;
        Context context;
        String str;
        Object obj2;
        C0772Hk1 c0772Hk2;
        Object rd1;
        Object obj3;
        long jLongValue;
        XU xu = XU.O;
        int i = this.V;
        if (i == 0) {
            Gg3.i(obj);
            c0772Hk1 = WD1.a;
            this.S = c0772Hk1;
            context = this.W;
            this.T = context;
            String str2 = this.X;
            this.U = str2;
            this.V = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            str = str2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.U;
            context = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            C0772Hk1 c0772Hk3 = WD1.a;
            ED1 ed1E = WD1.e(context);
            try {
                if (ed1E != null) {
                    C3042bE1 c3042bE1F = WD1.f(context);
                    List list = AbstractC3309cE1.a;
                    long jA = AbstractC3309cE1.a(c3042bE1F, System.currentTimeMillis(), SystemClock.elapsedRealtime());
                    if (jA > 0) {
                        rd1 = new ND1(jA);
                    } else {
                        try {
                            char[] charArray = str.toCharArray();
                            try {
                                boolean zIsEqual = MessageDigest.isEqual(AbstractC7956tb3.x(charArray, ed1E.b, ed1E.c, WD1.a()), ed1E.d);
                                try {
                                    AbstractC0450Ei.u(charArray);
                                    if (zIsEqual) {
                                        WD1.d(context).edit().putString("pin_waits", new JSONObject().put("f", 0).put("w", 0L).put("sw", 0L).put("se", 0L).put("b", 0L).toString()).commit();
                                        rd1 = PD1.a;
                                        c0772Hk2 = c0772Hk1;
                                    } else {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                                        try {
                                            long jB = WD1.b(context);
                                            int i2 = c3042bE1F.a;
                                            int i3 = i2 + 1;
                                            c0772Hk2 = c0772Hk1;
                                            if (i3 < 5) {
                                                jLongValue = 0;
                                            } else {
                                                int i4 = i2 - 4;
                                                List list2 = AbstractC3309cE1.a;
                                                int size = list2.size() - 1;
                                                if (i4 > size) {
                                                    i4 = size;
                                                }
                                                jLongValue = ((Number) list2.get(i4)).longValue();
                                            }
                                            WD1.d(context).edit().putString("pin_waits", new JSONObject().put("f", i3).put("w", jLongValue).put("sw", jCurrentTimeMillis).put("se", jElapsedRealtime).put("b", jB).toString()).commit();
                                            File file = AbstractC3806e6.a;
                                            AbstractC3806e6.c("APPLOCK pin wrong failures=" + i3 + " wait_ms=" + jLongValue);
                                            int i5 = 5 - i3;
                                            rd1 = new RD1(i5 < 0 ? 0 : i5, jLongValue);
                                        } catch (Throwable th) {
                                            th = th;
                                            C0772Hk1 c0772Hk4 = c0772Hk1;
                                            c0772Hk1 = c0772Hk4;
                                            obj2 = null;
                                            c0772Hk1.f(obj2);
                                            throw th;
                                        }
                                    }
                                    c0772Hk1 = c0772Hk2;
                                    obj3 = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj2 = null;
                                    c0772Hk1.f(obj2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                c0772Hk2 = c0772Hk1;
                                try {
                                    File file2 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("APPLOCK pin check unavailable ".concat(th3.getClass().getSimpleName()));
                                    QD1 qd1 = new QD1(th3.getClass().getSimpleName());
                                    AbstractC0450Ei.u(charArray);
                                    rd1 = qd1;
                                } catch (Throwable th4) {
                                    AbstractC0450Ei.u(charArray);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                    c0772Hk1.f(obj3);
                    return rd1;
                }
                rd1 = WD1.d(context).contains("pin_record") ? new QD1("record unreadable") : OD1.a;
                obj3 = null;
                c0772Hk1.f(obj3);
                return rd1;
            } catch (Throwable th6) {
                th = th6;
                obj2 = null;
                c0772Hk1.f(obj2);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            obj2 = null;
            c0772Hk1.f(obj2);
            throw th;
        }
    }
}
