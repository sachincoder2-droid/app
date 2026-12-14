package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: yo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9354yo1 {
    public static final C7592sE0 k = new C7592sE0();
    public static final SimpleDateFormat l;
    public static volatile C9354yo1 m;
    public final Context a;
    public final S72 b;
    public final File c;
    public final Object d;
    public final C2544Yl2 e;
    public final C2544Yl2 f;
    public final C2544Yl2 g;
    public final C2544Yl2 h;
    public volatile long i;
    public final C4273fq1 j;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        l = simpleDateFormat;
    }

    public C9354yo1(Context context) {
        this.a = context;
        this.b = S72.g.d(context);
        this.c = new File(context.getFilesDir(), "maya_notices.json");
        Object obj = new Object();
        this.d = obj;
        C2544Yl2 c2544Yl2A = U63.a(Q50.O);
        this.e = c2544Yl2A;
        this.f = c2544Yl2A;
        C2544Yl2 c2544Yl2A2 = U63.a(0);
        this.g = c2544Yl2A2;
        this.h = c2544Yl2A2;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(10L, timeUnit);
        this.j = AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
        synchronized (obj) {
            e(c());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(C9354yo1 c9354yo1, InterfaceC4174fU interfaceC4174fU) {
        C8818wo1 c8818wo1;
        Long l2;
        long jLongValue;
        C9354yo1 c9354yo2;
        Exception e;
        long j;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        List listD;
        String str;
        c9354yo1.getClass();
        if (interfaceC4174fU instanceof C8818wo1) {
            c8818wo1 = (C8818wo1) interfaceC4174fU;
            int i = c8818wo1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8818wo1.X = i - Integer.MIN_VALUE;
            } else {
                c8818wo1 = new C8818wo1(c9354yo1, interfaceC4174fU);
            }
        } else {
            c8818wo1 = new C8818wo1(c9354yo1, interfaceC4174fU);
        }
        Object obj = c8818wo1.V;
        XU xu = XU.O;
        int i2 = c8818wo1.X;
        ArrayList<C8282uo1> arrayList = null;
        if (i2 == 0) {
            Gg3.i(obj);
            synchronized (c9354yo1.d) {
                try {
                    Iterator it = c9354yo1.c().iterator();
                    if (it.hasNext()) {
                        l2 = new Long(((C8282uo1) it.next()).i);
                        while (it.hasNext()) {
                            Long l3 = new Long(((C8282uo1) it.next()).i);
                            if (l2.compareTo(l3) < 0) {
                                l2 = l3;
                            }
                        }
                    } else {
                        l2 = null;
                    }
                    jLongValue = l2 != null ? l2.longValue() : 0L;
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                String string = Settings.Secure.getString(c9354yo1.a.getContentResolver(), "android_id");
                if (string == null) {
                    string = "unknown";
                }
                jSONObject3.put("device_id", string);
                jSONObject3.put("version_code", 262);
                S72 s72 = c9354yo1.b;
                c8818wo1.R = c9354yo1;
                c8818wo1.S = jSONObject3;
                c8818wo1.T = jSONObject3;
                c8818wo1.U = jLongValue;
                c8818wo1.X = 1;
                Object objJ = s72.j(c8818wo1);
                if (objJ == xu) {
                    return xu;
                }
                j = jLongValue;
                jSONObject = jSONObject3;
                obj = objJ;
                c9354yo2 = c9354yo1;
                jSONObject2 = jSONObject;
            } catch (Exception e2) {
                c9354yo2 = c9354yo1;
                e = e2;
                e.getMessage();
                listD = null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c8818wo1.U;
            jSONObject2 = c8818wo1.T;
            jSONObject = c8818wo1.S;
            c9354yo2 = c8818wo1.R;
            try {
                Gg3.i(obj);
            } catch (Exception e3) {
                e = e3;
                e.getMessage();
                listD = null;
            }
        }
        if (((String) obj).length() <= 0) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 != null) {
            jSONObject2.put("license_key", str2);
        }
        if (j > 0) {
            SimpleDateFormat simpleDateFormat = l;
            synchronized (simpleDateFormat) {
                str = simpleDateFormat.format(Long.valueOf(j));
            }
            jSONObject2.put("since", str);
        }
        KT1 kt1 = new KT1();
        kt1.f(WM0.x + "/api/android/notices");
        String string2 = jSONObject.toString();
        Pattern pattern = C0432Ed1.d;
        C0432Ed1 c0432Ed1B = AbstractC2983b13.b("application/json");
        Charset charset = SD.a;
        Charset charsetA = c0432Ed1B.a(null);
        if (charsetA == null) {
            c0432Ed1B = AbstractC2983b13.d(c0432Ed1B + "; charset=utf-8");
        } else {
            charset = charsetA;
        }
        byte[] bytes = string2.getBytes(charset);
        int length = bytes.length;
        AbstractC5471kJ2.c(bytes.length, 0, length);
        kt1.d("POST", new NT1(c0432Ed1B, length, bytes, 0));
        GU1 gu1F = c9354yo2.j.b(kt1.a()).f();
        try {
            C6026mO1 c6026mO1 = gu1F.U;
            String strY = c6026mO1 != null ? c6026mO1.y() : null;
            if (strY == null) {
                strY = "";
            }
            JSONObject jSONObject4 = new JSONObject(strY);
            listD = jSONObject4.optBoolean("success", false) ? d(jSONObject4.optJSONArray("notices")) : null;
            AbstractC8254uh3.a(gu1F, null);
            if (listD == null) {
                return UG2.a;
            }
            c9354yo2.i = System.currentTimeMillis();
            if (listD.isEmpty()) {
                return UG2.a;
            }
            synchronized (c9354yo2.d) {
                try {
                    ArrayList arrayListC = c9354yo2.c();
                    HashSet hashSet = new HashSet();
                    Iterator it2 = arrayListC.iterator();
                    while (it2.hasNext()) {
                        hashSet.add(((C8282uo1) it2.next()).a);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listD) {
                        if (!hashSet.contains(((C8282uo1) obj2).a)) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList(AbstractC6552oM.l0(AbstractC6552oM.k0(AbstractC6552oM.c0(arrayList2, arrayListC), new C6793pF0(29)), 100));
                        c9354yo2.f(arrayList3);
                        c9354yo2.e(arrayList3);
                        arrayList = arrayList2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (arrayList == null) {
                return UG2.a;
            }
            for (C8282uo1 c8282uo1 : arrayList) {
                Context context = c9354yo2.a;
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_notices", AbstractC8765wc3.h(context, R.string.system_channel_notices, new Object[0]), 3));
                PendingIntent activity = PendingIntent.getActivity(context, c8282uo1.a.hashCode(), new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "notices").addFlags(335544320), 201326592);
                C0892Io1 c0892Io1 = new C0892Io1(context, "maya_notices");
                c0892Io1.B.icon = R.drawable.ic_stat_maya;
                c0892Io1.e = C0892Io1.c(c8282uo1.c);
                String str3 = c8282uo1.d;
                c0892Io1.f = C0892Io1.c(AbstractC8011tn2.o(str3) ? c8282uo1.h : str3);
                C0684Go1 c0684Go1 = new C0684Go1();
                c0684Go1.P = C0892Io1.c(str3);
                c0892Io1.e(c0684Go1);
                c0892Io1.d(16, true);
                c0892Io1.g = activity;
                notificationManager.notify(c8282uo1.a.hashCode(), c0892Io1.b());
            }
            return UG2.a;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC8254uh3.a(gu1F, th3);
                throw th4;
            }
        }
    }

    public static List d(JSONArray jSONArray) {
        long jCurrentTimeMillis;
        Object nu1;
        Long l2;
        if (jSONArray == null) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("id");
                String strOptString2 = jSONObjectOptJSONObject.optString("title");
                if (strOptString.length() != 0 && !AbstractC8011tn2.o(strOptString2)) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("icon", "info");
                    String strOptString4 = jSONObjectOptJSONObject.optString("body", "");
                    String strOptString5 = jSONObjectOptJSONObject.optString("type", "info");
                    String strOptString6 = jSONObjectOptJSONObject.optString("kind", "notice");
                    String strOptString7 = jSONObjectOptJSONObject.optString("linkUrl", "");
                    String strOptString8 = jSONObjectOptJSONObject.optString("linkLabel", "");
                    String strOptString9 = jSONObjectOptJSONObject.optString("createdAt");
                    if (strOptString9 == null || AbstractC8011tn2.o(strOptString9)) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    } else {
                        SimpleDateFormat simpleDateFormat = l;
                        synchronized (simpleDateFormat) {
                            try {
                                Date date = simpleDateFormat.parse(strOptString9);
                                nu1 = date != null ? Long.valueOf(date.getTime()) : null;
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            l2 = (Long) (nu1 instanceof NU1 ? null : nu1);
                        }
                        jCurrentTimeMillis = l2 != null ? l2.longValue() : System.currentTimeMillis();
                    }
                    arrayList.add(new C8282uo1(strOptString, strOptString3, strOptString2, strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, jCurrentTimeMillis, false));
                }
            }
        }
        return arrayList;
    }

    public final Object b(boolean z, InterfaceC4174fU interfaceC4174fU) {
        Object objH;
        UG2 ug2 = UG2.a;
        return ((z || System.currentTimeMillis() - this.i >= 300000) && (objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8550vo1(this, null), interfaceC4174fU)) == XU.O) ? objH : ug2;
    }

    public final ArrayList c() {
        String str = "info";
        String str2 = "";
        ArrayList arrayList = new ArrayList();
        try {
            String str3 = X53.b(this.c, C0880Il1.f0).a;
            if (str3 == null) {
                return arrayList;
            }
            JSONArray jSONArray = new JSONArray(str3);
            int length = jSONArray.length();
            int i = 0;
            while (i < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("id");
                if (strOptString.length() != 0) {
                    arrayList.add(new C8282uo1(strOptString, jSONObject.optString("icon", str), jSONObject.optString("title"), jSONObject.optString("body", str2), jSONObject.optString("type", str), jSONObject.optString("kind", "notice"), jSONObject.optString("linkUrl", str2), jSONObject.optString("linkLabel", str2), jSONObject.optLong("createdAt", 0L), jSONObject.optBoolean("read", false)));
                }
                i++;
                str = str;
                str2 = str2;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return arrayList;
    }

    public final void e(ArrayList arrayList) {
        List listK0 = AbstractC6552oM.k0(arrayList, new C9086xo1(0));
        C2544Yl2 c2544Yl2 = this.e;
        c2544Yl2.getClass();
        c2544Yl2.j(null, listK0);
        int i = 0;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if ((!((C8282uo1) it.next()).j) && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        C2544Yl2 c2544Yl3 = this.g;
        c2544Yl3.getClass();
        c2544Yl3.j(null, numValueOf);
    }

    public final void f(ArrayList arrayList) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C8282uo1 c8282uo1 = (C8282uo1) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", c8282uo1.a);
                jSONObject.put("icon", c8282uo1.b);
                jSONObject.put("title", c8282uo1.c);
                jSONObject.put("body", c8282uo1.d);
                jSONObject.put("type", c8282uo1.e);
                jSONObject.put("kind", c8282uo1.f);
                jSONObject.put("linkUrl", c8282uo1.g);
                jSONObject.put("linkLabel", c8282uo1.h);
                jSONObject.put("createdAt", c8282uo1.i);
                jSONObject.put("read", c8282uo1.j);
                jSONArray.put(jSONObject);
            }
            Bb3.o(this.c, jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
