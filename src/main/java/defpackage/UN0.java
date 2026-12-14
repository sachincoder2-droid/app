package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class UN0 {
    public static final C7592sE0 e = new C7592sE0();
    public static volatile UN0 f;
    public final Context a;
    public final SharedPreferences b;
    public volatile long c;
    public volatile boolean d;

    public UN0(Context context) {
        this.a = context;
        this.b = context.getSharedPreferences("maya_ring_trust", 0);
    }

    public final Set a() {
        Set setT0 = null;
        String string = this.b.getString("pc_ids", null);
        if (string != null) {
            List listD0 = AbstractC5868ln2.d0(string, new char[]{','}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD0) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            setT0 = AbstractC6552oM.t0(arrayList);
        }
        return setT0 == null ? V50.O : setT0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0058 A[Catch: all -> 0x002a, Exception -> 0x008a, TRY_LEAVE, TryCatch #1 {Exception -> 0x008a, blocks: (B:12:0x0026, B:27:0x0054, B:29:0x0058, B:32:0x005d), top: B:44:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x005d A[Catch: all -> 0x002a, Exception -> 0x008a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x008a, blocks: (B:12:0x0026, B:27:0x0054, B:29:0x0058, B:32:0x005d), top: B:44:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [SN0, fU] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final Object b(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        UN0 sn0;
        UN0 un0;
        JSONArray jSONArray;
        if (interfaceC4174fU instanceof SN0) {
            SN0 sn1 = (SN0) interfaceC4174fU;
            int i = sn1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                sn1.U = i - Integer.MIN_VALUE;
                sn0 = sn1;
            } else {
                sn0 = new SN0(this, interfaceC4174fU);
            }
        } else {
            sn0 = new SN0(this, interfaceC4174fU);
        }
        Object objQ = sn0.S;
        XU xu = XU.O;
        int i2 = sn0.U;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                un0 = sn0.R;
                try {
                    Gg3.i(objQ);
                    jSONArray = (JSONArray) objQ;
                    if (jSONArray == null) {
                        Boolean bool = Boolean.FALSE;
                        un0.d = false;
                        return bool;
                    }
                    un0.b.edit().putString("pc_ids", AbstractC6552oM.Q(Fh3.g(jSONArray), ",", null, null, null, 62)).apply();
                    un0.c = SystemClock.elapsedRealtime();
                    Boolean bool2 = Boolean.TRUE;
                    un0.d = false;
                    return bool2;
                } catch (Exception unused) {
                    Boolean bool3 = Boolean.FALSE;
                    un0.d = false;
                    return bool3;
                }
            }
            Gg3.i(objQ);
            if (this.d) {
                return Boolean.FALSE;
            }
            this.d = true;
            try {
                TN0 tn0 = new TN0(this, null);
                sn0.R = this;
                sn0.U = 1;
                objQ = AbstractC6885pb3.q(2500L, tn0, sn0);
                if (objQ == xu) {
                    return xu;
                }
                un0 = this;
                jSONArray = (JSONArray) objQ;
                if (jSONArray == null) {
                    Boolean bool4 = Boolean.FALSE;
                    un0.d = false;
                    return bool4;
                }
                un0.b.edit().putString("pc_ids", AbstractC6552oM.Q(Fh3.g(jSONArray), ",", null, null, null, 62)).apply();
                un0.c = SystemClock.elapsedRealtime();
                Boolean bool5 = Boolean.TRUE;
                un0.d = false;
                return bool5;
            } catch (Exception unused2) {
                un0 = this;
                Boolean bool6 = Boolean.FALSE;
                un0.d = false;
                return bool6;
            } catch (Throwable th) {
                th = th;
                sn0 = this;
                sn0.d = false;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
