package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: p73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6761p73 {
    public static final C6779pB2 a = new C6779pB2(0, new long[0], new Object[0]);
    public static C6986pz0 b;

    public static boolean a(Context context) {
        return d(context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName())));
    }

    public static boolean b(Context context) {
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        String packageName = context.getPackageName();
        StringBuilder sb = new StringBuilder("package:");
        sb.append(packageName);
        return d(context, intent.setData(Uri.parse(sb.toString()))) || d(context, new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c7 A[PHI: r6
  0x00c7: PHI (r6v4 java.lang.String) = 
  (r6v2 java.lang.String)
  (r6v3 java.lang.String)
  (r6v3 java.lang.String)
  (r6v2 java.lang.String)
  (r6v2 java.lang.String)
  (r6v2 java.lang.String)
  (r6v2 java.lang.String)
  (r6v1 java.lang.String)
  (r6v1 java.lang.String)
 binds: [B:74:0x010a, B:110:0x017e, B:115:0x018e, B:106:0x0173, B:82:0x0122, B:84:0x012a, B:86:0x0132, B:58:0x00d6, B:52:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ee A[PHI: r7
  0x00ee: PHI (r7v2 java.lang.String) = 
  (r7v1 java.lang.String)
  (r7v1 java.lang.String)
  (r7v1 java.lang.String)
  (r7v1 java.lang.String)
  (r7v1 java.lang.String)
  (r7v1 java.lang.String)
  (r7v0 java.lang.String)
  (r7v0 java.lang.String)
  (r7v0 java.lang.String)
  (r7v0 java.lang.String)
 binds: [B:118:0x0198, B:120:0x01a0, B:97:0x0154, B:99:0x015c, B:101:0x0164, B:103:0x016c, B:89:0x013c, B:91:0x0144, B:61:0x00df, B:63:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    public static String c(Throwable th) {
        boolean z;
        String str;
        ArrayList<Throwable> arrayList = new ArrayList(6);
        loop0: while (th != null && arrayList.size() < 6) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Throwable) it.next()) == th) {
                        break loop0;
                    }
                }
            }
            arrayList.add(th);
            th = th.getCause();
        }
        String lowerCase = AbstractC6552oM.Q(arrayList, " | ", null, null, C0880Il1.b0, 30).toLowerCase(Locale.ROOT);
        if (AbstractC5868ln2.x(lowerCase, "pinning failure", false) || AbstractC5868ln2.x(lowerCase, "pin verification failed", false)) {
            return "pin";
        }
        if (AbstractC5868ln2.x(lowerCase, "eperm", false) || AbstractC5868ln2.x(lowerCase, "operation not permitted", false)) {
            return "blocked";
        }
        if (AbstractC5868ln2.x(lowerCase, "not verified", false)) {
            z = true;
        } else {
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Throwable th2 = (Throwable) it2.next();
                        if ((th2 instanceof CertificateException) || (th2 instanceof CertPathValidatorException)) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        for (Throwable th3 : arrayList) {
            String message = th3.getMessage();
            if (message == null) {
                message = "";
            }
            String lowerCase2 = message.toLowerCase(Locale.ROOT);
            if (th3 instanceof UnknownHostException) {
                str = "dns";
            } else {
                String str2 = "tls";
                if (!(th3 instanceof SSLException)) {
                    String str3 = "connect_timeout";
                    if (th3 instanceof SocketTimeoutException) {
                        if (AbstractC5868ln2.x(lowerCase, "handshake", false)) {
                            str = str2;
                        } else if (AbstractC5868ln2.x(lowerCase, "failed to connect", false) || AbstractC5868ln2.x(lowerCase, "connect timed out", false)) {
                            str = str3;
                        } else {
                            str = "read_timeout";
                        }
                    } else if (th3 instanceof InterruptedIOException) {
                        str = AbstractC5868ln2.x(lowerCase2, "interrupt", false) ? "interrupted" : "timeout";
                    } else {
                        str2 = "no_route";
                        if (th3 instanceof NoRouteToHostException) {
                            str = str2;
                        } else if (th3 instanceof ConnectException) {
                            str = "refused";
                            if (!AbstractC5868ln2.x(lowerCase, "refused", false)) {
                                if (AbstractC5868ln2.x(lowerCase, "unreachable", false) || AbstractC5868ln2.x(lowerCase, "enetunreach", false) || AbstractC5868ln2.x(lowerCase, "ehostunreach", false)) {
                                    str = str2;
                                } else if (AbstractC5868ln2.x(lowerCase, "timed out", false) || AbstractC5868ln2.x(lowerCase, "etimedout", false)) {
                                    str = str3;
                                } else {
                                    str = "connect";
                                }
                            }
                        } else {
                            str3 = "reset";
                            if (!(th3 instanceof SocketException)) {
                                str2 = "eof";
                                if (th3 instanceof EOFException) {
                                    str = str2;
                                } else {
                                    if (th3 instanceof IOException) {
                                        if (AbstractC5868ln2.x(lowerCase2, "unexpected end of stream", false)) {
                                            str = str2;
                                        } else if (AbstractC5868ln2.x(lowerCase2, "stream was reset", false) || AbstractC5868ln2.x(lowerCase2, "connection reset", false)) {
                                            str = str3;
                                        }
                                    }
                                    str = null;
                                }
                            } else if (AbstractC5868ln2.x(lowerCase2, "reset", false) || AbstractC5868ln2.x(lowerCase2, "abort", false) || AbstractC5868ln2.x(lowerCase2, "broken pipe", false) || AbstractC5868ln2.x(lowerCase2, "epipe", false)) {
                                str = str3;
                            } else if (AbstractC5868ln2.x(lowerCase2, "unreachable", false)) {
                                str = str2;
                            } else {
                                str = "socket";
                            }
                        }
                    }
                } else if (z) {
                    str = "tls_cert";
                } else {
                    str = str2;
                }
            }
            if (str != null) {
                return str;
            }
        }
        return "other";
    }

    public static boolean d(Context context, Intent intent) {
        Object nu1;
        C7191qj1.z("system screen");
        try {
            context.startActivity(intent.addFlags(268435456));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return !(nu1 instanceof NU1);
    }

    public static boolean e(Context context) {
        String packageName = context.getPackageName();
        StringBuilder sb = new StringBuilder("package:");
        sb.append(packageName);
        return d(context, new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse(sb.toString()))) || d(context, new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"));
    }
}
