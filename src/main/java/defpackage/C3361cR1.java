package defpackage;

import android.os.SystemClock;
import android.util.Base64;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: cR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3361cR1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ NR1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3361cR1(NR1 nr1, int i) {
        super(1);
        this.P = i;
        this.Q = nr1;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object nu1;
        Object nu2;
        switch (this.P) {
            case 0:
                Object obj2 = EnumC8134uF2.Q;
                try {
                    UN0 un0G = UN0.e.g(this.Q.a);
                    boolean z = un0G.c != 0 && SystemClock.elapsedRealtime() - un0G.c < 120000;
                    Set setA = un0G.a();
                    String string = obj != null ? obj.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    int length = string.length();
                    nu1 = EnumC8134uF2.P;
                    if (length != 0 && !string.equals("null")) {
                        if (setA.contains(string)) {
                            nu1 = EnumC8134uF2.O;
                        } else if (!z) {
                            nu1 = obj2;
                        }
                        break;
                    } else if (!z) {
                        nu1 = obj2;
                    }
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (!(nu1 instanceof NU1)) {
                    obj2 = nu1;
                }
                return (EnumC8134uF2) obj2;
            case 1:
                try {
                    nu2 = LV1.a.c(this.Q.a, (String) obj);
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                return (String) nu2;
            case 2:
                return Boolean.valueOf(this.Q.s.containsKey((String) obj));
            default:
                byte[] bArr = (byte[]) obj;
                NR1 nr1 = this.Q;
                Jf3 jf3 = nr1.B;
                C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
                if (c0922Iw != null && AbstractC2894ag3.b(c0922Iw.b, "ring") && !c0922Iw.l && bArr.length != 0) {
                    if (!nr1.a0) {
                        nr1.a0 = true;
                        NR1.F("RING first-out sr=16000");
                    }
                    Object obj3 = c0922Iw.d.a;
                    String str = c0922Iw.a;
                    String strEncodeToString = Base64.encodeToString(bArr, 2);
                    JSONObject jSONObject = new JSONObject();
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    nr1.H(jSONObject.put("to_device", obj3).put("type", "voice.audio").put("payload", new JSONObject().put("pcm", strEncodeToString).put("sr", 16000).put("call_id", str)));
                }
                return UG2.a;
        }
    }
}
