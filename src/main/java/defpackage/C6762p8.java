package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6762p8 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6762p8(Context context, int i) {
        super(2);
        this.P = i;
        this.Q = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws JSONException {
        Object nu1;
        boolean z;
        switch (this.P) {
            case 0:
                String str = (String) obj;
                Long l = (Long) obj2;
                C0432Ed1 c0432Ed1 = AbstractC4352g8.a;
                Context context = this.Q;
                String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
                if (strD.length() == 0) {
                    return new IH2(3, "no_relay");
                }
                String strConcat = strD.concat("/v1/agentic/unlock");
                int[] iArr = C4816hs0.a;
                if (!C4816hs0.b(strConcat)) {
                    return new IH2(6, "host");
                }
                C0432Ed1 c0432Ed2 = C8648wA0.a;
                String strB = C8648wA0.b(context);
                if (strB.length() == 0 || strB.equals("unknown")) {
                    return new IH2(6, "bad_device");
                }
                if (l != null && l.longValue() > 0) {
                    AbstractC4352g8.b = l.longValue() - System.currentTimeMillis();
                }
                int[] iArr2 = C4103fC0.a;
                String strD2 = C4103fC0.d(context);
                String str2 = "";
                if (strD2 == null) {
                    strD2 = "";
                }
                boolean z2 = C4103fC0.c;
                String strA = YM0.a();
                JSONObject jSONObjectQ = AbstractC0094Ax.q("device_id", strB, "app_version", "5.2.73");
                jSONObjectQ.put("signature_hash", strD2);
                jSONObjectQ.put("tamper", z2);
                jSONObjectQ.put("nonce", strA);
                jSONObjectQ.put("rules_want", 1);
                if (str.length() > 0) {
                    jSONObjectQ.put("rules_have", str);
                }
                String string = jSONObjectQ.toString();
                KT1 kt1F = AbstractC6494o8.f(strConcat);
                for (Map.Entry entry : C8648wA0.k(System.currentTimeMillis() + AbstractC4352g8.b, strB, string).entrySet()) {
                    kt1F.c((String) entry.getKey(), (String) entry.getValue());
                }
                C0432Ed1 c0432Ed1D = AbstractC4352g8.a;
                Charset charset = SD.a;
                if (c0432Ed1D != null) {
                    Charset charsetA = c0432Ed1D.a(null);
                    if (charsetA == null) {
                        Pattern pattern = C0432Ed1.d;
                        c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                    } else {
                        charset = charsetA;
                    }
                }
                byte[] bytes = string.getBytes(charset);
                int length = bytes.length;
                AbstractC5471kJ2.c(bytes.length, 0, length);
                kt1F.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
                try {
                    GU1 gu1F = ((C4273fq1) AbstractC4352g8.c.getValue()).b(kt1F.a()).f();
                    try {
                        int i = gu1F.R;
                        String strD3 = gu1F.T.d("X-Maya-Relay");
                        if (strD3 == null) {
                            strD3 = null;
                        }
                        boolean zB = AbstractC2894ag3.b(strD3, "1");
                        C6026mO1 c6026mO1 = gu1F.U;
                        String strY = c6026mO1 != null ? c6026mO1.y() : null;
                        if (strY != null) {
                            str2 = strY;
                        }
                        KH2 kh2C = Se3.c(str2, i, zB);
                        AbstractC8254uh3.a(gu1F, null);
                        return kh2C;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(gu1F, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    return new JH2(1, e.getClass().getSimpleName());
                }
            case 1:
                GD0 gd0 = MayaForegroundService.T5;
                Context context2 = this.Q;
                GD0.G(context2, new Intent(context2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.START_CODING").putExtra("extra_code_slug", (String) obj).putExtra("extra_text", (String) obj2));
                return UG2.a;
            case 2:
                GD0 gd1 = MayaForegroundService.T5;
                Context context3 = this.Q;
                GD0.G(context3, new Intent(context3, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SEND_IMAGE").putExtra("extra_image_uri", ((Uri) obj).toString()).putExtra("extra_text", (String) obj2));
                return UG2.a;
            case 3:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC6905pf3.c(new DV0(this.Q, 9), null, false, null, null, null, null, null, null, PO.a, c7639sQ, 805306368, 510);
                }
                return UG2.a;
            case 4:
                S60 s60 = (S60) obj;
                double dDoubleValue = ((Number) obj2).doubleValue();
                Context context4 = this.Q;
                try {
                    if (AbstractC7404rY0.j()) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("TTS-LOCAL speed pack=" + s60.b() + " late in a conversation rtf=" + C8770wd3.A(dDoubleValue) + " - not remembered (slow-phone switch)");
                    } else {
                        String strZ = C8770wd3.z(s60);
                        int iP = C8770wd3.p();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C7345rJ1 c7345rJ1 = C7345rJ1.a;
                        long j = C7345rJ1.k;
                        SharedPreferences.Editor editorD = AbstractC0094Ax.d(0, context4, "ondevice_voice");
                        String strH = AbstractC1329Mu.h("late.", s60.b());
                        long jRound = Math.round(1000.0d * dDoubleValue);
                        StringBuilder sb = new StringBuilder();
                        sb.append(strZ);
                        sb.append("|");
                        sb.append(iP);
                        sb.append("|0|");
                        sb.append(jRound);
                        PU1.h(sb, "|0|", jCurrentTimeMillis, "|");
                        editorD.putString(strH, AbstractC3708dj.i(j, "|session", sb)).apply();
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("TTS-LOCAL speed pack=" + s60.b() + " TOO SLOW in a conversation rtf=" + C8770wd3.A(dDoubleValue) + " - remembered for a day, the next sessions start late");
                    }
                    break;
                } catch (Throwable unused) {
                }
                return UG2.a;
            case 5:
                long jLongValue = ((Number) obj).longValue();
                double dDoubleValue2 = ((Number) obj2).doubleValue();
                C5197jI0 c5197jI0 = C5197jI0.a;
                Context context5 = this.Q;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                synchronized (c5197jI0) {
                    try {
                        SharedPreferences sharedPreferences = context5.getApplicationContext().getSharedPreferences("ondevice_voice", 0);
                        if (C5197jI0.d < 0) {
                            try {
                                nu1 = Long.valueOf(sharedPreferences.getLong("late_warned_at", 0L));
                            } catch (Throwable th3) {
                                nu1 = new NU1(th3);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = 0L;
                            }
                            C5197jI0.d = ((Number) nu1).longValue();
                        }
                        long j2 = C5197jI0.d;
                        if (jLongValue >= 1500 && (j2 <= 0 || jCurrentTimeMillis2 < j2 || jCurrentTimeMillis2 - j2 >= 300000)) {
                            C5197jI0.d = jCurrentTimeMillis2;
                            try {
                                sharedPreferences.edit().putLong("late_warned_at", jCurrentTimeMillis2).apply();
                                break;
                            } catch (Throwable unused2) {
                            }
                            C2544Yl2 c2544Yl2 = C5197jI0.b;
                            Long lValueOf = Long.valueOf(jCurrentTimeMillis2 + 4000);
                            c2544Yl2.getClass();
                            c2544Yl2.j(null, lValueOf);
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                if (z) {
                    try {
                        File file3 = AbstractC3806e6.a;
                        AbstractC3806e6.c("VOICE hunter_local late-warning late_ms=" + jLongValue + " pace=" + String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1)));
                        break;
                    } catch (Throwable unused3) {
                    }
                }
                return UG2.a;
            default:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                C0673Gl2 c0673Gl2 = C0673Gl2.a;
                Context context6 = this.Q;
                C2432Xj2 c2432Xj2 = C0673Gl2.b;
                if (c2432Xj2 == null) {
                    c2432Xj2 = new C2432Xj2(context6);
                    C0673Gl2.b = c2432Xj2;
                }
                return c2432Xj2.a(str3, "hunter-ondevice", str4);
        }
    }
}
