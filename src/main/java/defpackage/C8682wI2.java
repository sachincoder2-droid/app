package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.core.content.FileProvider;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: wI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8682wI2 {
    public static final C0715Gw0 m = new C0715Gw0(16);
    public static volatile C8682wI2 n;
    public final Context a;
    public final S72 b;
    public final C2544Yl2 c;
    public final C2544Yl2 d;
    public final C2544Yl2 e;
    public final C2544Yl2 f;
    public long g;
    public final C3639dU h;
    public C2020Tk2 i;
    public final C3208br2 j;
    public volatile boolean k;
    public volatile C6278nK1 l;

    public C8682wI2(Context context) {
        this.a = context;
        this.b = S72.g.d(context);
        C2544Yl2 c2544Yl2A = U63.a(null);
        this.c = c2544Yl2A;
        this.d = c2544Yl2A;
        C2544Yl2 c2544Yl2A2 = U63.a(E10.a);
        this.e = c2544Yl2A2;
        this.f = c2544Yl2A2;
        this.h = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.j = new C3208br2(C8823wp2.q0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:48|99|49|(1:106)(1:52)) */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0120  */
    /* JADX WARN: Code duplicated, block: B:48:0x013d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0156  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0242  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x015e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015f, code lost:
    
        r5 = r0;
        r0 = r13;
        r13 = r14;
        r14 = r15;
        r15 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0165, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0166, code lost:
    
        r15 = r9;
        r18 = r5;
        r5 = r0;
        r0 = r13;
        r13 = r12;
        r12 = r18;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0186 -> B:16:0x004b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x01ac -> B:44:0x011e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.C8682wI2 r19, defpackage.C4665hI2 r20, defpackage.InterfaceC4174fU r21) throws defpackage.C5480kM, defpackage.C5199jI2, org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8682wI2.a(wI2, hI2, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(C8682wI2 c8682wI2, File file, Context context, InterfaceC4174fU interfaceC4174fU) {
        C7075qI2 c7075qI2;
        Object nu1;
        c8682wI2.getClass();
        if (interfaceC4174fU instanceof C7075qI2) {
            c7075qI2 = (C7075qI2) interfaceC4174fU;
            int i = c7075qI2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7075qI2.W = i - Integer.MIN_VALUE;
            } else {
                c7075qI2 = new C7075qI2(c8682wI2, interfaceC4174fU);
            }
        } else {
            c7075qI2 = new C7075qI2(c8682wI2, interfaceC4174fU);
        }
        Object objH = c7075qI2.U;
        Object obj = XU.O;
        int i2 = c7075qI2.W;
        if (i2 == 0) {
            Gg3.i(objH);
            C4665hI2 c4665hI2 = (C4665hI2) c8682wI2.c.getValue();
            String str = c4665hI2 != null ? c4665hI2.e : null;
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C7342rI2 c7342rI2 = new C7342rI2(c8682wI2, file, str, null);
            c7075qI2.R = c8682wI2;
            c7075qI2.S = file;
            c7075qI2.T = context;
            c7075qI2.W = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c7342rI2, c7075qI2);
            if (objH != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        context = c7075qI2.T;
        file = c7075qI2.S;
        c8682wI2 = c7075qI2.R;
        Gg3.i(objH);
        String str2 = (String) objH;
        boolean zB = AbstractC2894ag3.b(str2, "signer-unread");
        obj = UG2.a;
        if (zB) {
            C2544Yl2 c2544Yl2 = c8682wI2.e;
            D10 d10 = new D10(5, AbstractC8765wc3.h(c8682wI2.a, R.string.system_update_err_unverified, new Object[0]));
            c2544Yl2.getClass();
            c2544Yl2.j(null, d10);
        } else if (str2.length() > 0) {
            try {
                file.delete();
            } catch (Throwable unused) {
            }
            c8682wI2.l = null;
            if (str2.equals("signer")) {
                int[] iArr = C4103fC0.a;
                C4103fC0.c = true;
            }
            C2544Yl2 c2544Yl3 = c8682wI2.e;
            D10 d11 = new D10(str2.equals("signer") ? 4 : 3, str2.equals("signer") ? AbstractC8765wc3.h(c8682wI2.a, R.string.system_update_err_not_ours, new Object[0]) : AbstractC8765wc3.h(c8682wI2.a, R.string.system_update_err_bad_file, new Object[0]));
            c2544Yl3.getClass();
            c2544Yl3.j(null, d11);
        } else {
            Context context2 = c8682wI2.a;
            try {
                nu1 = FileProvider.d(context2, context2.getPackageName() + ".fileprovider", file);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            Uri uri = (Uri) nu1;
            C2544Yl2 c2544Yl4 = c8682wI2.e;
            if (uri == null) {
                D10 d12 = new D10(8, AbstractC8765wc3.h(context2, R.string.system_update_err_installer, new Object[0]));
                c2544Yl4.getClass();
                c2544Yl4.j(null, d12);
            } else {
                F10 f10 = F10.a;
                c2544Yl4.getClass();
                c2544Yl4.j(null, f10);
                if (Ra3.c(context2, uri, context)) {
                    c8682wI2.g("installer opened from=" + (context != null ? "app" : "background") + " canInstall=" + (c8682wI2.a.getPackageManager().canRequestPackageInstalls() ? "yes" : "no"));
                    if (context == null) {
                        c8682wI2.h();
                    }
                } else {
                    c8682wI2.g("installer could not be opened");
                    c2544Yl4.j(null, new G10(file));
                    c8682wI2.h();
                }
            }
        }
        return obj;
    }

    public static void n(String str) {
        try {
            AbstractC3806e6.c(str);
        } catch (Throwable unused) {
        }
    }

    public final File c(C4665hI2 c4665hI2) {
        return new File(o(), AbstractC1329Mu.g("maya-", c4665hI2.a, ".apk"));
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01c8 A[EDGE_INSN: B:109:0x01c8->B:110:0x01c9 BREAK  A[LOOP:0: B:69:0x0139->B:80:0x0154]] */
    /* JADX WARN: Code duplicated, block: B:127:0x0271  */
    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0293 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:58:0x0103  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object d(boolean z, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5735lI2 c5735lI2;
        C8682wI2 c8682wI2;
        C8682wI2 c8682wI3;
        AbstractC2093Ud abstractC2093Ud;
        C1781Rd c1781Rd;
        JSONObject jSONObject;
        boolean z2;
        C4665hI2 c4665hI2;
        C4665hI2 c4665hI3;
        Object nu1;
        Object nu2;
        File file;
        ExecutorC8203uX executorC8203uX;
        C6003mI2 c6003mI2;
        if (interfaceC4174fU instanceof C5735lI2) {
            c5735lI2 = (C5735lI2) interfaceC4174fU;
            int i = c5735lI2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5735lI2.V = i - Integer.MIN_VALUE;
            } else {
                c5735lI2 = new C5735lI2(this, interfaceC4174fU);
            }
        } else {
            c5735lI2 = new C5735lI2(this, interfaceC4174fU);
        }
        Object objJ = c5735lI2.T;
        XU xu = XU.O;
        int i2 = c5735lI2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                C8682wI2 c8682wI4 = (C8682wI2) c5735lI2.R;
                Gg3.i(objJ);
                c8682wI2 = c8682wI4;
            } else if (i2 == 2) {
                c8682wI3 = (C8682wI2) c5735lI2.R;
                Gg3.i(objJ);
                abstractC2093Ud = (AbstractC2093Ud) objJ;
                if (abstractC2093Ud instanceof C1781Rd) {
                    c1781Rd = (C1781Rd) abstractC2093Ud;
                } else {
                    c1781Rd = null;
                }
                if (c1781Rd != null) {
                    jSONObject = c1781Rd.a;
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c8682wI3.k = z2;
                if (jSONObject == null) {
                    c8682wI3.g = System.currentTimeMillis();
                    return c8682wI3.c.getValue();
                }
                if (jSONObject.optBoolean("success", false) && jSONObject.optBoolean("update_available", false)) {
                    String strOptString = jSONObject.optString("apk_url");
                    String lowerCase = jSONObject.optString("apk_sha256").toLowerCase(Locale.ROOT);
                    if (AbstractC8011tn2.o(strOptString) || lowerCase.length() != 64) {
                        c4665hI2 = null;
                        break;
                    }
                    int i3 = 0;
                    while (true) {
                        if (i3 >= lowerCase.length()) {
                            try {
                                nu1 = Uri.parse(strOptString);
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = null;
                            }
                            Uri uri = (Uri) nu1;
                            if (uri != null && AbstractC8011tn2.n(uri.getScheme(), "https")) {
                                try {
                                    nu2 = Uri.parse(WM0.x).getHost();
                                } catch (Throwable th2) {
                                    nu2 = new NU1(th2);
                                }
                                if (nu2 instanceof NU1) {
                                    nu2 = null;
                                }
                                String str = (String) nu2;
                                if (str != null && str.length() != 0 && AbstractC8011tn2.n(uri.getHost(), str)) {
                                    c4665hI2 = new C4665hI2(jSONObject.optInt("latest_version_code", 0), jSONObject.optString("latest_version_name"), jSONObject.optString("release_notes"), strOptString, lowerCase, jSONObject.optBoolean("mandatory", false));
                                    break;
                                }
                                break;
                            }
                        } else {
                            char cCharAt = lowerCase.charAt(i3);
                            if (('0' <= cCharAt && cCharAt < ':') || ('a' <= cCharAt && cCharAt < 'g')) {
                                i3++;
                            }
                        }
                        c4665hI2 = null;
                        break;
                    }
                }
                c4665hI2 = null;
                break;
                c8682wI3.g = System.currentTimeMillis();
                C4665hI2 c4665hI4 = (C4665hI2) c8682wI3.c.getValue();
                c8682wI3.c.i(c4665hI2);
                if (c4665hI2 != null && (c4665hI4 == null || c4665hI4.a != c4665hI2.a)) {
                    Context context = c8682wI3.a;
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    notificationManager.createNotificationChannel(new NotificationChannel("maya_updates", AbstractC8765wc3.h(c8682wI3.a, R.string.system_channel_updates, new Object[0]), 3));
                    C0892Io1 c0892Io1 = new C0892Io1(context, "maya_updates");
                    c0892Io1.B.icon = R.drawable.ic_stat_maya;
                    c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.system_update_available_title, new Object[0]));
                    c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(context, R.string.system_update_available_text, c4665hI2.b));
                    c0892Io1.d(16, true);
                    c0892Io1.g = c8682wI3.j();
                    try {
                        notificationManager.notify(8, c0892Io1.b());
                    } catch (Throwable unused) {
                    }
                }
                if (c4665hI2 == null && (c8682wI3.e.getValue() instanceof E10)) {
                    c5735lI2.R = c8682wI3;
                    c5735lI2.S = c4665hI2;
                    c5735lI2.V = 3;
                    Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8414vI2(c8682wI3, c4665hI2, null), c5735lI2);
                    if (objH == xu) {
                        return xu;
                    }
                    c4665hI3 = c4665hI2;
                    objJ = objH;
                    file = (File) objJ;
                    if (file != null) {
                        C2544Yl2 c2544Yl2 = c8682wI3.e;
                        G10 g10 = new G10(file);
                        c2544Yl2.getClass();
                        c2544Yl2.j(null, g10);
                    } else {
                        executorC8203uX = AbstractC5651l00.b;
                        c6003mI2 = new C6003mI2(c8682wI3, c4665hI3, null);
                        c5735lI2.R = c4665hI3;
                        c5735lI2.S = null;
                        c5735lI2.V = 4;
                        if (AbstractC5030if3.h(executorC8203uX, c6003mI2, c5735lI2) == xu) {
                            return xu;
                        }
                    }
                }
            } else if (i2 == 3) {
                c4665hI3 = c5735lI2.S;
                c8682wI3 = (C8682wI2) c5735lI2.R;
                Gg3.i(objJ);
                file = (File) objJ;
                if (file != null) {
                    C2544Yl2 c2544Yl3 = c8682wI3.e;
                    G10 g11 = new G10(file);
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, g11);
                } else {
                    executorC8203uX = AbstractC5651l00.b;
                    c6003mI2 = new C6003mI2(c8682wI3, c4665hI3, null);
                    c5735lI2.R = c4665hI3;
                    c5735lI2.S = null;
                    c5735lI2.V = 4;
                    if (AbstractC5030if3.h(executorC8203uX, c6003mI2, c5735lI2) == xu) {
                        return xu;
                    }
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4665hI3 = (C4665hI2) c5735lI2.R;
                Gg3.i(objJ);
            }
            return c4665hI3;
        }
        Gg3.i(objJ);
        if (!z && System.currentTimeMillis() - this.g < 10800000) {
            return this.c.getValue();
        }
        S72 s72 = this.b;
        c5735lI2.R = this;
        c5735lI2.V = 1;
        objJ = s72.j(c5735lI2);
        if (objJ == xu) {
            return xu;
        }
        c8682wI2 = this;
        String str2 = (String) objJ;
        JSONObject jSONObject2 = new JSONObject();
        if (str2.length() > 0) {
            jSONObject2.put("license_key", str2);
        }
        String string = Settings.Secure.getString(c8682wI2.a.getContentResolver(), "android_id");
        if (string == null) {
            string = "unknown";
        }
        jSONObject2.put("device_id", string);
        jSONObject2.put("current_version_code", 262);
        C4273fq1 c4273fq1 = C9558za2.a;
        String string2 = Settings.Secure.getString(c8682wI2.a.getContentResolver(), "android_id");
        if (string2 == null) {
            string2 = "unknown";
        }
        c5735lI2.R = c8682wI2;
        c5735lI2.V = 2;
        objJ = C9558za2.d("/api/license/android-update-check", jSONObject2, string2, 0L, c5735lI2, 248);
        if (objJ == xu) {
            return xu;
        }
        c8682wI3 = c8682wI2;
        abstractC2093Ud = (AbstractC2093Ud) objJ;
        if (abstractC2093Ud instanceof C1781Rd) {
            c1781Rd = (C1781Rd) abstractC2093Ud;
        } else {
            c1781Rd = null;
        }
        if (c1781Rd != null) {
            jSONObject = c1781Rd.a;
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        c8682wI3.k = z2;
        if (jSONObject == null) {
            c8682wI3.g = System.currentTimeMillis();
            return c8682wI3.c.getValue();
        }
        if (jSONObject.optBoolean("success", false)) {
            c4665hI2 = null;
            break;
        }
        c4665hI2 = null;
        break;
        c8682wI3.g = System.currentTimeMillis();
        C4665hI2 c4665hI5 = (C4665hI2) c8682wI3.c.getValue();
        c8682wI3.c.i(c4665hI2);
        if (c4665hI2 != null) {
            Context context2 = c8682wI3.a;
            NotificationManager notificationManager2 = (NotificationManager) context2.getSystemService("notification");
            notificationManager2.createNotificationChannel(new NotificationChannel("maya_updates", AbstractC8765wc3.h(c8682wI3.a, R.string.system_channel_updates, new Object[0]), 3));
            C0892Io1 c0892Io2 = new C0892Io1(context2, "maya_updates");
            c0892Io2.B.icon = R.drawable.ic_stat_maya;
            c0892Io2.e = C0892Io1.c(AbstractC8765wc3.h(context2, R.string.system_update_available_title, new Object[0]));
            c0892Io2.f = C0892Io1.c(AbstractC8765wc3.h(context2, R.string.system_update_available_text, c4665hI2.b));
            c0892Io2.d(16, true);
            c0892Io2.g = c8682wI3.j();
            notificationManager2.notify(8, c0892Io2.b());
        }
        return c4665hI2 == null ? c4665hI2 : c4665hI2;
    }

    public final void e(Context context) {
        C2544Yl2 c2544Yl2 = this.e;
        I10 i10 = (I10) c2544Yl2.getValue();
        if (i10 instanceof C10 ? true : AbstractC2894ag3.b(i10, H10.a)) {
            return;
        }
        boolean z = i10 instanceof G10;
        C3639dU c3639dU = this.h;
        if (z) {
            AbstractC5030if3.f(c3639dU, null, 0, new C6271nI2(this, (G10) i10, context, null), 3);
            return;
        }
        C4665hI2 c4665hI2 = (C4665hI2) this.c.getValue();
        if (c4665hI2 == null) {
            return;
        }
        C2020Tk2 c2020Tk2 = this.i;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        C10 c10 = new C10(0.0f, 0L, -1L);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c10);
        this.i = AbstractC5030if3.f(c3639dU, null, 0, new C6539oI2(this, c4665hI2, context, null), 3);
    }

    public final long f() {
        Object nu1;
        try {
            nu1 = Long.valueOf(o().getUsableSpace());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = Long.MAX_VALUE;
        }
        return ((Number) nu1).longValue();
    }

    public final void g(String str) {
        C4665hI2 c4665hI2 = (C4665hI2) this.c.getValue();
        n("UPDATE install v" + (c4665hI2 != null ? c4665hI2.a : 0) + ": " + str);
    }

    public final void h() {
        Context context = this.a;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel("maya_updates", AbstractC8765wc3.h(context, R.string.system_channel_updates, new Object[0]), 3));
        C4665hI2 c4665hI2 = (C4665hI2) this.c.getValue();
        String str = c4665hI2 != null ? c4665hI2.b : null;
        if (str == null) {
            str = "";
        }
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_updates");
        c0892Io1.B.icon = R.drawable.ic_stat_maya;
        c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.system_update_downloaded_title, str));
        c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(context, R.string.system_update_downloaded_text, new Object[0]));
        c0892Io1.d(16, true);
        c0892Io1.g = j();
        try {
            notificationManager.notify(8, c0892Io1.b());
        } catch (Throwable unused) {
        }
    }

    public final void i() {
        C2544Yl2 c2544Yl2 = this.e;
        if (((I10) c2544Yl2.getValue()) instanceof F10) {
            C4665hI2 c4665hI2 = (C4665hI2) this.c.getValue();
            E10 e10 = E10.a;
            c2544Yl2.getClass();
            c2544Yl2.j(null, e10);
            g("back in the app without installing");
            if (c4665hI2 == null) {
                return;
            }
            AbstractC5030if3.f(this.h, null, 0, new C7878tI2(this, c4665hI2, null), 3);
        }
    }

    public final PendingIntent j() {
        Context context = this.a;
        return PendingIntent.getActivity(context, 8, new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "license").addFlags(335544320), 201326592);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    public final String k(File file, boolean z) {
        Object nu1;
        Object nu2;
        Object nu3;
        String str;
        C6278nK1 c6278nK1;
        try {
            nu1 = Long.valueOf(file.length());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1L;
        }
        long jLongValue = ((Number) nu1).longValue();
        try {
            nu2 = Long.valueOf(file.lastModified());
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = -1L;
        }
        long jLongValue2 = ((Number) nu2).longValue();
        if (!z && jLongValue > 0 && (c6278nK1 = this.l) != null && AbstractC2894ag3.b((String) c6278nK1.Q, file.getAbsolutePath()) && c6278nK1.O == jLongValue && c6278nK1.P == jLongValue2) {
            return (String) c6278nK1.R;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i);
                        th = th;
                        nu3 = new NU1(th);
                        str = (String) (nu3 instanceof NU1 ? null : nu3);
                        if (str != null && jLongValue > 0) {
                            this.l = new C6278nK1(jLongValue, jLongValue2, file.getAbsolutePath(), str);
                        }
                        return str;
                    }
                    AbstractC8254uh3.a(fileInputStream, null);
                    nu3 = AbstractC0450Ei.D(messageDigest.digest(), "", null, null, IF2.U, 30);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC8254uh3.a(fileInputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                nu3 = new NU1(th);
            }
        } catch (Throwable th6) {
            th = th6;
        }
        str = (String) (nu3 instanceof NU1 ? null : nu3);
        if (str != null) {
            this.l = new C6278nK1(jLongValue, jLongValue2, file.getAbsolutePath(), str);
        }
        return str;
    }

    public final int l(File file) {
        Signature[] apkContentsSigners;
        int[] iArr = C4103fC0.a;
        String absolutePath = file.getAbsolutePath();
        Context context = this.a;
        List listE = C4103fC0.e(context);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listE, 10));
        Iterator it = listE.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            int[] iArr2 = C4103fC0.a;
            if (!zHasNext) {
                break;
            }
            arrayList.add(C4103fC0.f(C4103fC0.c((byte[]) it.next())));
        }
        Set setT0 = AbstractC6552oM.t0(arrayList);
        try {
            PackageManager packageManager = context.getPackageManager();
            int i = Build.VERSION.SDK_INT;
            PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(absolutePath, i >= 28 ? 134217792 : 64);
            if (packageArchiveInfo == null) {
                apkContentsSigners = null;
            } else if (i < 28 || packageArchiveInfo.signingInfo == null) {
                apkContentsSigners = packageArchiveInfo.signatures;
            } else {
                SigningInfo signingInfo = packageArchiveInfo.signingInfo;
                apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
            }
            Set set = setT0;
            boolean z = packageArchiveInfo != null;
            boolean zB = AbstractC2894ag3.b(packageArchiveInfo != null ? packageArchiveInfo.packageName : null, context.getPackageName());
            if (apkContentsSigners == null) {
                apkContentsSigners = new Signature[0];
            }
            ArrayList arrayList2 = new ArrayList(apkContentsSigners.length);
            for (Signature signature : apkContentsSigners) {
                arrayList2.add(C4103fC0.f(C4103fC0.c(signature.toByteArray())));
            }
            return AbstractC0834Ia.b(set, z, zB, arrayList2);
        } catch (Exception unused) {
            return 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x014d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0154 A[Catch: all -> 0x0044, TryCatch #4 {all -> 0x0044, blocks: (B:12:0x003f, B:70:0x014e, B:72:0x0154, B:74:0x016f, B:76:0x017c, B:77:0x0187, B:67:0x012c), top: B:136:0x003f, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x016f A[Catch: all -> 0x0044, TryCatch #4 {all -> 0x0044, blocks: (B:12:0x003f, B:70:0x014e, B:72:0x0154, B:74:0x016f, B:76:0x017c, B:77:0x0187, B:67:0x012c), top: B:136:0x003f, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x017c A[Catch: all -> 0x0044, TryCatch #4 {all -> 0x0044, blocks: (B:12:0x003f, B:70:0x014e, B:72:0x0154, B:74:0x016f, B:76:0x017c, B:77:0x0187, B:67:0x012c), top: B:136:0x003f, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x014b -> B:70:0x014e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(defpackage.C4665hI2 r26, java.io.File r27, defpackage.InterfaceC4174fU r28) {
        /*
            Method dump skipped, instruction units count: 634
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8682wI2.m(hI2, java.io.File, fU):java.lang.Object");
    }

    public final File o() {
        Object nu1;
        Context context = this.a;
        try {
            nu1 = context.getExternalFilesDir("updates");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        File file = (File) nu1;
        if (file == null) {
            file = new File(context.getFilesDir(), "updates");
        }
        file.mkdirs();
        return file;
    }

    public final File p(C4665hI2 c4665hI2) {
        File fileC = c(c4665hI2);
        if (!fileC.exists() || fileC.length() == 0) {
            return null;
        }
        boolean z = false;
        String strK = k(fileC, false);
        if (strK != null && strK.equalsIgnoreCase(c4665hI2.e)) {
            z = true;
        }
        if (!z) {
            fileC.delete();
        }
        if (z) {
            return fileC;
        }
        return null;
    }
}
