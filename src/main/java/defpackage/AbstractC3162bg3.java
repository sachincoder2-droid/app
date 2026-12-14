package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: bg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3162bg3 {
    public static C6986pz0 a;

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC4174fU a(InterfaceC4174fU interfaceC4174fU, InterfaceC0555Fi0 interfaceC0555Fi0, Object obj) {
        if (interfaceC0555Fi0 instanceof AbstractC5337jp) {
            return ((AbstractC5337jp) interfaceC0555Fi0).r(interfaceC4174fU, obj);
        }
        PU puH = interfaceC4174fU.h();
        return puH == O50.O ? new MC0(interfaceC4174fU, interfaceC0555Fi0, obj) : new NC0(interfaceC4174fU, puH, interfaceC0555Fi0, obj);
    }

    public static ExecutorC3510d00 b() {
        if (ExecutorC3510d00.P != null) {
            return ExecutorC3510d00.P;
        }
        synchronized (ExecutorC3510d00.class) {
            try {
                if (ExecutorC3510d00.P == null) {
                    ExecutorC3510d00.P = new ExecutorC3510d00(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ExecutorC3510d00.P;
    }

    public static ExecutorC1418Nq0 c() {
        if (ExecutorC1418Nq0.Q != null) {
            return ExecutorC1418Nq0.Q;
        }
        synchronized (ExecutorC1418Nq0.class) {
            try {
                if (ExecutorC1418Nq0.Q == null) {
                    ExecutorC1418Nq0.Q = new ExecutorC1418Nq0(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ExecutorC1418Nq0.Q;
    }

    public static InterfaceC4174fU d(InterfaceC4174fU interfaceC4174fU) {
        AbstractC4710hU abstractC4710hU = interfaceC4174fU instanceof AbstractC4710hU ? (AbstractC4710hU) interfaceC4174fU : null;
        if (abstractC4710hU == null) {
            return interfaceC4174fU;
        }
        InterfaceC4174fU interfaceC4174fU2 = abstractC4710hU.Q;
        if (interfaceC4174fU2 != null) {
            return interfaceC4174fU2;
        }
        InterfaceC4978iU interfaceC4978iU = (InterfaceC4978iU) abstractC4710hU.h().N(Ki3.S);
        InterfaceC4174fU c4313g00 = interfaceC4978iU != null ? new C4313g00((QU) interfaceC4978iU, abstractC4710hU) : abstractC4710hU;
        abstractC4710hU.Q = c4313g00;
        return c4313g00;
    }

    public static KD0 e() {
        if (KD0.Q != null) {
            return KD0.Q;
        }
        synchronized (KD0.class) {
            try {
                if (KD0.Q == null) {
                    KD0.Q = new KD0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return KD0.Q;
    }

    public static String f(String str, JSONObject jSONObject) {
        List<String> listJ0 = AbstractC6552oM.j0(Z42.n(Z42.d(jSONObject.keys())));
        StringBuilder sb = new StringBuilder(str);
        sb.append('|');
        for (String str2 : listJ0) {
            sb.append(str2);
            sb.append('=');
            Object objOpt = jSONObject.opt(str2);
            String string = objOpt != null ? objOpt.toString() : null;
            if (string == null) {
                string = "";
            }
            sb.append(AbstractC5868ln2.s0(string).toString());
            sb.append((char) 1);
        }
        return sb.toString();
    }

    public static ScheduledExecutorServiceC8017tp0 g() {
        if (AbstractC9532zU0.a != null) {
            return AbstractC9532zU0.a;
        }
        synchronized (AbstractC9532zU0.class) {
            try {
                if (AbstractC9532zU0.a == null) {
                    AbstractC9532zU0.a = new ScheduledExecutorServiceC8017tp0(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return AbstractC9532zU0.a;
    }

    public static Object h(InterfaceC4174fU interfaceC4174fU, InterfaceC0555Fi0 interfaceC0555Fi0, Object obj) {
        PU puH = interfaceC4174fU.h();
        Object oc0 = puH == O50.O ? new OC0(interfaceC4174fU) : new PC0(interfaceC4174fU, puH);
        ZF2.d(2, interfaceC0555Fi0);
        return interfaceC0555Fi0.j(obj, oc0);
    }
}
