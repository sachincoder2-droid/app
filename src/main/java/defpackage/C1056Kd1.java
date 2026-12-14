package defpackage;

import android.content.Context;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Kd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1056Kd1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public File S;
    public JSONObject T;
    public JSONArray U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ File X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1056Kd1(File file, Context context, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = file;
        this.Y = context;
        this.Z = i;
    }

    public static final void x(File file, String str) {
        try {
            AbstractC3946ed0.f(file, System.currentTimeMillis() + " " + str + "\n");
        } catch (Throwable unused) {
        }
        File file2 = AbstractC3806e6.a;
        PU1.f("MEMSEARCH bench ", str);
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1056Kd1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1056Kd1 c1056Kd1 = new C1056Kd1(this.X, this.Y, this.Z, interfaceC4174fU);
        c1056Kd1.W = obj;
        return c1056Kd1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[Catch: all -> 0x00bd, TryCatch #5 {all -> 0x00bd, blocks: (B:27:0x00a8, B:29:0x00b6, B:33:0x00c0), top: B:56:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        JSONArray jSONArray;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        File file;
        JSONArray jSONArray2;
        String message;
        String strP0;
        XU xu = XU.O;
        int i = this.V;
        File file2 = this.X;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.W;
                File file3 = new File(file2, "bench_progress.txt");
                JSONObject jSONObject3 = new JSONObject();
                JSONArray jSONArray3 = new JSONArray();
                try {
                    file3.delete();
                    new File(file2, "bench_result.json").delete();
                    x(file3, "start");
                    C1160Ld1 c1160Ld1 = C1160Ld1.a;
                    Context context = this.Y;
                    File file4 = this.X;
                    int i2 = this.Z;
                    C9024xb c9024xb = new C9024xb(wu, file3);
                    this.W = wu;
                    this.S = file3;
                    this.T = jSONObject3;
                    this.U = jSONArray3;
                    this.V = 1;
                    jSONArray = jSONArray3;
                    jSONObject = jSONObject3;
                    try {
                        if (C1160Ld1.a(context, file4, i2, jSONObject3, jSONArray3, c9024xb, this) == xu) {
                            return xu;
                        }
                        jSONObject2 = jSONObject;
                        file = file3;
                        jSONArray2 = jSONArray;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject2 = jSONObject;
                        file = file3;
                        jSONArray2 = jSONArray;
                        String simpleName = th.getClass().getSimpleName();
                        message = th.getMessage();
                        if (message != null) {
                            strP0 = AbstractC5868ln2.p0(200, message);
                        } else {
                            strP0 = null;
                        }
                        jSONArray2.put(simpleName + ": " + strP0);
                        x(file, "failed ".concat(th.getClass().getSimpleName()));
                        jSONObject2.put("errors", jSONArray2);
                        AbstractC3946ed0.q(new File(file2, "bench_result.json"), jSONObject2.toString(2));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    jSONArray = jSONArray3;
                    jSONObject = jSONObject3;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONArray2 = this.U;
                jSONObject2 = this.T;
                file = this.S;
                try {
                    Gg3.i(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        String simpleName2 = th.getClass().getSimpleName();
                        message = th.getMessage();
                        if (message != null) {
                            strP0 = AbstractC5868ln2.p0(200, message);
                        } else {
                            strP0 = null;
                        }
                        jSONArray2.put(simpleName2 + ": " + strP0);
                        x(file, "failed ".concat(th.getClass().getSimpleName()));
                        jSONObject2.put("errors", jSONArray2);
                        AbstractC3946ed0.q(new File(file2, "bench_result.json"), jSONObject2.toString(2));
                    } finally {
                        jSONObject2.put("errors", jSONArray2);
                        try {
                            AbstractC3946ed0.q(new File(file2, "bench_result.json"), jSONObject2.toString(2));
                        } catch (Throwable unused) {
                        }
                        C1160Ld1.b.set(false);
                    }
                }
            }
            x(file, "done");
            jSONObject2.put("errors", jSONArray2);
            AbstractC3946ed0.q(new File(file2, "bench_result.json"), jSONObject2.toString(2));
        } catch (Throwable unused2) {
        }
        return UG2.a;
    }
}
