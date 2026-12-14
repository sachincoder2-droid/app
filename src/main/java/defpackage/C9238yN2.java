package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.security.crypto.MasterKey;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: yN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9238yN2 {
    public static volatile long A;
    public static volatile long B;
    public static volatile int C;
    public static volatile long D;
    public static volatile String E;
    public static volatile long F;
    public static volatile long G;
    public static volatile List H;
    public static final Set I;
    public static final Object J;
    public static C0991Jn0 K;
    public static int L;
    public static volatile float M;
    public static volatile InterfaceC0035Ai0 N;
    public static volatile Future O;
    public static volatile long P;
    public static volatile long Q;
    public static volatile long R;
    public static volatile boolean S;
    public static volatile C8434vN2 T;
    public static final Set U;
    public static volatile long V;
    public static final Set W;
    public static volatile boolean X;
    public static volatile InterfaceC0139Bi0 Y;
    public static volatile boolean Z;
    public static final C9238yN2 a = new C9238yN2();
    public static volatile int a0;
    public static final Map b;
    public static volatile int b0;
    public static final Map c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static Context h;
    public static volatile boolean i;
    public static final Object j;
    public static ArrayList k;
    public static ArrayList l;
    public static ArrayList m;
    public static volatile boolean n;
    public static volatile boolean o;
    public static volatile String p;
    public static volatile float q;
    public static volatile String r;
    public static volatile String s;
    public static volatile String t;
    public static volatile float u;
    public static volatile long v;
    public static volatile float w;
    public static volatile C6104mg1 x;
    public static volatile String y;
    public static volatile long z;

    static {
        Map mapG = PU0.g(new C5911ly1("boss", 100), new C5911ly1("family", 70), new C5911ly1("friend", 40), new C5911ly1("guest", 10), new C5911ly1("blocked", 0));
        b = mapG;
        c = PU0.g(new C5911ly1("owner", "boss"), new C5911ly1("master", "boss"), new C5911ly1("admin", "boss"), new C5911ly1("creator", "boss"), new C5911ly1("malik", "boss"), new C5911ly1("family member", "family"), new C5911ly1("trusted", "family"), new C5911ly1("deputy", "family"), new C5911ly1("wife", "family"), new C5911ly1("husband", "family"), new C5911ly1("brother", "family"), new C5911ly1("sister", "family"), new C5911ly1("bhai", "family"), new C5911ly1("behen", "family"), new C5911ly1("papa", "family"), new C5911ly1("mummy", "family"), new C5911ly1("mom", "family"), new C5911ly1("dad", "family"), new C5911ly1("ghar", "family"), new C5911ly1("buddy", "friend"), new C5911ly1("dost", "friend"), new C5911ly1("yaar", "friend"), new C5911ly1("stranger", "guest"), new C5911ly1("visitor", "guest"), new C5911ly1("unknown", "guest"), new C5911ly1("ajnabi", "guest"), new C5911ly1("banned", "blocked"), new C5911ly1("denied", "blocked"), new C5911ly1("no access", "blocked"), new C5911ly1("block", "blocked"));
        d = mapG.keySet();
        e = B52.i("get_weather", "get_time", "get_current_time", "get_date", "tell_joke", "get_news", "remember_fact", "search_web", "search_stock", "get_stock_quote", "get_stock_history", "play_music", "play_youtube", "youtube_search", "pause_media", "resume_media", "next_track", "previous_track", "now_playing", "get_battery_status", "whose_voice", "list_voices");
        f = B52.i("enroll_voice", "set_voice_role", "remove_voice", "arm_guard", "disarm_guard", "set_listen_mode", "factory_reset", "wipe_device", "enroll_face", "forget_face", "unlock_phone");
        g = B52.i("make_call", "send_sms", "whatsapp_send_message", "whatsapp_send_file", "whatsapp_send_voice_note", "whatsapp_call", "whatsapp_handle_chat", "whatsapp_stop_handling", "smart_home_control", "look_through_camera", "take_photo", "take_selfie", "record_video", "delete_file", "share_file", "share_text", "nearby_send", "create_website", "update_website", "delete_website", "huntercode_task", "huntercode_push_github", "huntercode_deploy", "deploy_website", "unpublish_website", "website_data", "sos_alert", "add_favorite", "remove_favorite", "set_alarm", "set_timer", "type_text", "start_screen_share", "fill_form", "press_keys", "web_fill", "web_click", "web_submit", "instagram", "facebook", "maya_settings", "whose_face", "list_faces", "who_is_in_photo", "photos_of_person", "copy_photos_to_folder", "share_photo_with_everyone_in_it", "look_at_file", "edit_photo", "post_to_social", "reel_editor");
        j = new Object();
        k = new ArrayList();
        l = new ArrayList();
        m = new ArrayList();
        p = "Boss";
        q = 0.4f;
        r = "everyone";
        s = "";
        t = "";
        a0 = 5;
        y = "";
        E = "";
        H = Q50.O;
        I = Collections.synchronizedSet(new LinkedHashSet());
        J = new Object();
        K = new C0991Jn0(200, 0);
        b0 = 5;
        U = B52.i("unlock_phone", "set_touch_guard", "disarm_guard", "arm_guard", "set_listen_mode", "factory_reset", "wipe_device", "enroll_voice", "remove_voice", "set_voice_role", "enroll_face", "forget_face");
        W = B52.i("go_to_sleep", "find_tool", "cancel_agent_task", "cancel_mission", "lock_device");
    }

    public static float A() {
        float f2 = q;
        return AbstractC9316yf3.e(Math.max(f2 - 0.05f, 0.25f), f2);
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0334 A[PHI: r2
  0x0334: PHI (r2v11 int) = (r2v8 int), (r2v9 int), (r2v9 int) binds: [B:145:0x0332, B:161:0x036b, B:162:0x036d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0128  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c3  */
    public static C7898tN2 B(float[] fArr, boolean z2) {
        Set setT0;
        boolean z3;
        float f2;
        C1912Sj2 c1912Sj2;
        C0887In0 c0887In0;
        String str;
        String str2;
        int i2;
        EnumC0783Hn0 enumC0783Hn0;
        boolean z4;
        String str3;
        int i3;
        List list;
        float[] fArrA;
        s();
        synchronized (j) {
            try {
                ZB0 zb0E = AbstractC6820pM.e(k);
                ArrayList arrayList = new ArrayList();
                YB0 it = zb0E.iterator();
                while (it.Q) {
                    Object next = it.next();
                    if (!((Collection) l.get(((Number) next).intValue())).isEmpty()) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(R((JSONObject) k.get(((Number) it2.next()).intValue())));
                }
                setT0 = AbstractC6552oM.t0(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator it3 = setT0.iterator();
        while (true) {
            z3 = false;
            if (!it3.hasNext()) {
                break;
            }
            String str4 = (String) it3.next();
            C0457Ej2 c0457Ej2 = C0561Fj2.g;
            Context context = h;
            if (context == null) {
                context = null;
            }
            C0561Fj2 c0561Fj2E = C0457Ej2.e(context, str4);
            if (c0561Fj2E != null && (fArrA = c0561Fj2E.a(fArr)) != null) {
                C8128uE0 c8128uE0 = LZ1.d;
                Context context2 = h;
                LZ1 lz1B = C8128uE0.b(context2 == null ? null : context2, str4);
                map.put(str4, fArrA);
                map2.put(str4, lz1B);
                map3.put(str4, lz1B != null ? lz1B.a(fArrA) : new float[0]);
            }
        }
        if (map.isEmpty()) {
            return new C7898tN2("Unknown", "unknown", 0.0f, false, null, null, false, 5, 0.0f, null, null, 1888);
        }
        String str5 = "";
        String str6 = "";
        synchronized (j) {
            try {
                int size = l.size();
                int i4 = -1;
                String strOptString = "";
                int i5 = 0;
                int i6 = -1;
                float f3 = -1.0f;
                float f4 = -1.0f;
                while (true) {
                    f2 = 1.0f;
                    if (i5 >= size) {
                        break;
                    }
                    List list2 = (List) l.get(i5);
                    if (list2.isEmpty()) {
                        map3 = map3;
                        z4 = z3;
                        str3 = str6;
                        i3 = size;
                    } else {
                        String strR = R((JSONObject) k.get(i5));
                        float[] fArr2 = (float[]) map.get(strR);
                        if (fArr2 == null) {
                            map3 = map3;
                            z4 = z3;
                            str3 = str6;
                            i3 = size;
                        } else {
                            LZ1 lz1 = (LZ1) map2.get(strR);
                            float[] fArr3 = (float[]) map3.get(strR);
                            float[] fArr4 = fArr3 == null ? new float[0] : fArr3;
                            List list3 = (List) AbstractC6552oM.L(i5, m);
                            str3 = str6;
                            int size2 = list2.size();
                            i3 = size;
                            int i7 = 0;
                            float f5 = -1.0f;
                            while (i7 < size2) {
                                List list4 = list2;
                                float[] fArr5 = (float[]) list2.get(i7);
                                int i8 = size2;
                                if (fArr5.length == fArr2.length) {
                                    C0457Ej2 c0457Ej3 = C0561Fj2.g;
                                    float fD = C0457Ej2.d(fArr2, fArr5);
                                    float[] fArr6 = list3 != null ? (float[]) AbstractC6552oM.L(i7, list3) : null;
                                    if (lz1 == null || fArr6 == null) {
                                        list = list3;
                                    } else {
                                        list = list3;
                                        if (fArr4.length == 2 && fArr6.length == 2) {
                                            fD = 1.0f / (((float) Math.exp((-(((((fD - fArr4[0]) / fArr4[1]) + ((fD - fArr6[0]) / fArr6[1])) * 0.5f) - lz1.b)) / lz1.c)) + 1.0f);
                                        }
                                        if (fD > f5) {
                                            f5 = fD;
                                        }
                                    }
                                    if (fD > f5) {
                                        f5 = fD;
                                    }
                                } else {
                                    list = list3;
                                }
                                i7++;
                                size2 = i8;
                                list2 = list4;
                                list3 = list;
                            }
                            z4 = false;
                            if (f5 >= 0.0f) {
                                if (f5 > f3) {
                                    strOptString = ((JSONObject) k.get(i5)).optString("name", "Someone");
                                    i6 = i4;
                                    i4 = i5;
                                    f4 = f3;
                                    str5 = strR;
                                    f3 = f5;
                                } else if (f5 > f4) {
                                    i6 = i5;
                                    f4 = f5;
                                }
                            }
                        }
                    }
                    i5++;
                    z3 = z4;
                    size = i3;
                    map3 = map3;
                    str6 = str3;
                }
                boolean z5 = z3;
                String str7 = str6;
                if (i4 < 0) {
                    i2 = 5;
                    map = map;
                    str2 = str7;
                    c0887In0 = null;
                } else {
                    JSONObject jSONObject = (JSONObject) k.get(i4);
                    float[] fArr7 = (float[]) map.get(str5);
                    if (map2.get(str5) == null) {
                        f2 = 0.78f;
                    }
                    float f6 = q * f2;
                    float f7 = q;
                    float fE = AbstractC9316yf3.e(Math.max(f7 - 0.05f, 0.25f), f7) * f2;
                    boolean z6 = !((!(i6 >= 0 ? true : z5) || f4 < 0.0f || f3 - f4 >= 0.06f) ? z5 : true);
                    String strOptString2 = jSONObject.optString("name", "Someone");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strOptString3 = jSONObject.optString("role", "guest");
                    C1912Sj2 c1912Sj3 = new C1912Sj2(strOptString2, q0(strOptString3), strOptString3);
                    if (i6 >= 0) {
                        JSONObject jSONObject2 = (JSONObject) k.get(i6);
                        String strOptString4 = jSONObject2.optString("role", "guest");
                        c1912Sj2 = new C1912Sj2(jSONObject2.optString("name", "Someone"), q0(strOptString4), strOptString4);
                    } else {
                        c1912Sj2 = null;
                    }
                    C1808Rj2 c1808Rj2I = AbstractC7534s13.i(c1912Sj3, f3, c1912Sj2, f4, f6, fE, E, jCurrentTimeMillis - F);
                    if (strOptString3.equals("boss")) {
                        boolean z7 = (z6 || c1912Sj2 == null || AbstractC2894ag3.b(c1912Sj2.b, strOptString3)) ? false : true;
                        if (f3 < f6 - (f2 * 0.15f)) {
                            enumC0783Hn0 = EnumC0783Hn0.LOW;
                        } else if (z7) {
                            enumC0783Hn0 = EnumC0783Hn0.TIE;
                        } else {
                            enumC0783Hn0 = f3 >= f6 ? EnumC0783Hn0.ACCEPTED : EnumC0783Hn0.NEAR;
                        }
                        c0887In0 = new C0887In0(enumC0783Hn0, z7 ? c1912Sj2.a : "");
                    } else {
                        c0887In0 = null;
                    }
                    C1912Sj2 c1912Sj4 = c1808Rj2I.c;
                    C8434vN2 c8434vN2 = c1912Sj4 != null ? new C8434vN2(strOptString3, c1912Sj4.a, c1912Sj4.b) : null;
                    int iC = AbstractC0094Ax.C(c1808Rj2I.a);
                    if (iC == 0) {
                        if (z2 && (str = c1808Rj2I.d) != null) {
                            E = str;
                            F = jCurrentTimeMillis;
                        }
                        return new C7898tN2(strOptString2, c1808Rj2I.b, AbstractC9316yf3.b(f3, 0.0f), true, fArr7, strOptString, false, 1, fArr.length / 16000.0f, c8434vN2, c0887In0, 64);
                    }
                    if (iC == 1) {
                        return new C7898tN2(strOptString2, c1808Rj2I.b, AbstractC9316yf3.b(f3, 0.0f), true, fArr7, strOptString, true, 2, 0.0f, c8434vN2, c0887In0, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                    }
                    int i9 = 3;
                    if (iC != 2) {
                        i2 = i9;
                        str2 = str7;
                    } else {
                        float f8 = q;
                        int iC2 = AbstractC0094Ax.C((z6 && f3 < Math.min(0.15f, AbstractC9316yf3.e(Math.max(f8 - 0.05f, 0.25f), f8)) * f2) ? 1 : 2);
                        if (iC2 != 0) {
                            if (iC2 != 1) {
                                throw new C6288nN();
                            }
                            i9 = 4;
                        }
                        if (z6 || i6 < 0) {
                            i2 = i9;
                            str2 = str7;
                        } else {
                            String strOptString5 = jSONObject.optString("role", "guest");
                            String strOptString6 = ((JSONObject) k.get(i6)).optString("role", "guest");
                            str2 = q0(strOptString5) <= q0(strOptString6) ? strOptString5 : strOptString6;
                            i2 = i9;
                        }
                    }
                }
                return new C7898tN2("Unknown", AbstractC8011tn2.o(str2) ? "unknown" : str2, AbstractC9316yf3.b(f3, 0.0f), false, (float[]) map.get(str5), strOptString, false, i2, 0.0f, null, c0887In0, 832);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static C7898tN2 C(byte[] bArr) {
        if (!F() || !y()) {
            return null;
        }
        int length = bArr.length / 2;
        float[] fArr = new float[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            fArr[i2] = ((short) ((bArr[i3 + 1] << 8) | (bArr[i3] & 255))) / 32768.0f;
        }
        C8128uE0 c8128uE0 = C2912ak2.d;
        Context context = h;
        if (context == null) {
            context = null;
        }
        float[] fArr2 = (float[]) c8128uE0.k(context).c(fArr).O;
        if (fArr2.length < ((int) 16000.0f)) {
            return null;
        }
        return B(fArr2, true);
    }

    public static int D(String str) {
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        Iterator it = k.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (AbstractC0094Ax.j("name", (JSONObject) it.next()).toLowerCase(Locale.ROOT).equals(lowerCase)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static void E(Context context) {
        if (i) {
            return;
        }
        synchronized (j) {
            if (i) {
                return;
            }
            h = context.getApplicationContext();
            L();
            M();
            N();
            i = true;
            Z();
            b0();
            K();
            k.size();
        }
    }

    public static boolean F() {
        return i && n;
    }

    public static void G(String str, String str2) {
        StringBuilder sb;
        s();
        synchronized (j) {
            int iD = D(str);
            int iD2 = D(str2);
            if (iD >= 0 && iD2 >= 0) {
                String strOptString = ((JSONObject) k.get(iD)).optString("id");
                String strOptString2 = ((JSONObject) k.get(iD2)).optString("id");
                if (strOptString.compareTo(strOptString2) <= 0) {
                    sb = new StringBuilder();
                    sb.append(strOptString);
                    sb.append("|");
                    sb.append(strOptString2);
                } else {
                    sb = new StringBuilder();
                    sb.append(strOptString2);
                    sb.append("|");
                    sb.append(strOptString);
                }
                I.add(sb.toString());
                j0();
                o0("GUARD twins kept");
            }
        }
    }

    public static boolean H(String str, String str2) {
        List<C7638sP2> list = H;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C7638sP2 c7638sP2 : list) {
            C7370rP2 c7370rP2 = c7638sP2.a;
            boolean zC = Gf3.c(c7370rP2.b, str);
            C7370rP2 c7370rP3 = c7638sP2.b;
            if ((zC && Gf3.c(c7370rP3.b, str2)) || (Gf3.c(c7370rP2.b, str2) && Gf3.c(c7370rP3.b, str))) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList I() {
        ArrayList arrayList;
        s();
        synchronized (j) {
            ArrayList<JSONObject> arrayList2 = k;
            arrayList = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            for (JSONObject jSONObject : arrayList2) {
                arrayList.add(new C7866tF2(jSONObject.optString("name"), jSONObject.optString("role", "guest"), jSONObject.optString("note", "")));
            }
        }
        return arrayList;
    }

    public static String J() {
        String str = r;
        if (q(str).equals("boss")) {
            return str;
        }
        C0442Eg c0442Eg = C0442Eg.a;
        if (!C0442Eg.b.d()) {
            return str;
        }
        Set set = AbstractC4163fR0.a;
        return (C0442Eg.b.j() && C0442Eg.b.a() == EnumC0338Dg.OWNER_ONLY) ? "boss" : str;
    }

    public static void K() {
        Object nu1;
        String str;
        try {
            nu1 = Bb3.k(new File(n(), "health.json"), C7091qM2.Y);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C3440cj c3440cj = (C3440cj) nu1;
        if (c3440cj == null || (str = c3440cj.a) == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (Math.abs(((float) jSONObject.optDouble("bar", -1.0d)) - q) > 0.001f) {
                return;
            }
            C0991Jn0 c0991Jn0L = C1799Rh1.l(jSONObject.optString("kinds"), jSONObject.optString("tie_with"));
            synchronized (J) {
                K = c0991Jn0L;
            }
        } catch (Throwable unused) {
        }
    }

    public static void L() {
        k = new ArrayList();
        l = new ArrayList();
        C3440cj c3440cjK = Bb3.k(new File(n(), "profiles.json"), C7091qM2.Z);
        int i2 = c3440cjK.b;
        if (i2 == 4) {
            o0("GUARDIAN profiles.json unreadable and no backup — enrolment lost, kept as .corrupt");
        } else if (i2 == 2) {
            o0("GUARDIAN profiles.json torn — loaded the previous good write");
        }
        String str = c3440cjK.a;
        if (str == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("profiles");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i3);
                k.add(jSONObject);
                l.add(Y(jSONObject));
                if (AbstractC2894ag3.b(jSONObject.optString("role"), "boss")) {
                    p = jSONObject.optString("name", "Boss");
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void M() {
        float fOptDouble;
        C3440cj c3440cjK = Bb3.k(new File(n(), "state.json"), C7091qM2.a0);
        int i2 = c3440cjK.b;
        boolean z2 = true;
        if (i2 == 4) {
            ArrayList arrayList = k;
            if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                z2 = false;
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (AbstractC2894ag3.b(((JSONObject) it.next()).optString("role"), "boss")) {
                    }
                }
                z2 = false;
            }
            n = z2;
            o0("GUARDIAN state.json unreadable and no backup — enabled=" + n + " (from enrolment), armed=false");
            return;
        }
        if (i2 == 2) {
            o0("GUARDIAN state.json torn — loaded the previous good write");
        }
        String str = c3440cjK.a;
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            n = jSONObject.optBoolean("enabled", false);
            o = jSONObject.optBoolean("armed", false);
            p = jSONObject.optString("boss_name", p);
            r = q(jSONObject.optString("listen_mode", "everyone"));
            if (jSONObject.optInt("threshold_epoch", 1) < 3) {
                jSONObject.optDouble("threshold", -1.0d);
                fOptDouble = 0.4f;
            } else {
                fOptDouble = (float) jSONObject.optDouble("threshold", 0.4000000059604645d);
            }
            q = fOptDouble;
            M = (float) jSONObject.optDouble("bar_capped_from", 0.0d);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("twins_kept");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i3);
                    if (!(!AbstractC8011tn2.o(strOptString))) {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        I.add(strOptString);
                    }
                }
            }
            Float fValueOf = q > 0.5501f ? Float.valueOf(0.55f) : null;
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue();
                o0("GUARDIAN bar capped from=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(q)}, 1)) + " to=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1)));
                M = q;
                q = fFloatValue;
                j0();
            }
        } catch (Exception unused) {
        }
    }

    public static void N() throws JSONException {
        Object nu1;
        int i2;
        Object next;
        C7638sP2 c7638sP2;
        int size = k.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                Iterator it = Gf3.a(s0()).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        c7638sP2 = (C7638sP2) next;
                    }
                } while (!AbstractC2894ag3.b(c7638sP2.a.c, c7638sP2.b.c));
                nu1 = (C7638sP2) next;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            C7638sP2 c7638sP3 = (C7638sP2) (nu1 instanceof NU1 ? null : nu1);
            if (c7638sP3 != null) {
                Iterator it2 = k.iterator();
                int i4 = 0;
                while (true) {
                    i2 = -1;
                    if (!it2.hasNext()) {
                        i4 = -1;
                        break;
                    } else if (AbstractC2894ag3.b(((JSONObject) it2.next()).optString("id"), c7638sP3.a.a)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                Iterator it3 = k.iterator();
                int i5 = 0;
                while (it3.hasNext()) {
                    if (AbstractC2894ag3.b(((JSONObject) it3.next()).optString("id"), c7638sP3.b.a)) {
                        i2 = i5;
                        break;
                    }
                    i5++;
                }
                if (i4 >= 0 && i2 >= 0 && i4 != i2) {
                    ArrayList arrayList = new ArrayList(C6536oI.W(AbstractC6552oM.c0((Iterable) l.get(i2), (Collection) l.get(i4))));
                    t0((JSONObject) k.get(i4), arrayList);
                    l.set(i4, arrayList);
                    try {
                        T(((JSONObject) k.get(i2)).optString("id"), ((JSONObject) k.get(i4)).optString("id"));
                    } catch (Throwable unused) {
                    }
                    String strOptString = ((JSONObject) k.get(i2)).optString("name");
                    k.remove(i2);
                    l.remove(i2);
                    if (AbstractC8011tn2.n(AbstractC5868ln2.s0(p).toString(), AbstractC5868ln2.s0(strOptString).toString()) && AbstractC2894ag3.b(c7638sP3.a.c, "boss")) {
                        p = c7638sP3.a.b;
                    }
                    String str = c7638sP3.a.c;
                    int size2 = arrayList.size();
                    String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7638sP3.b())}, 1));
                    StringBuilder sbL = AbstractC1329Mu.l("GUARDIAN merged twins role=", size2, str, " prints=", " share=");
                    sbL.append(str2);
                    o0(sbL.toString());
                    z2 = true;
                }
            }
        }
        if (z2) {
            i0();
            j0();
        }
    }

    public static void O() {
        if (!i || S) {
            return;
        }
        S = true;
        Thread thread = new Thread(new RunnableC9441z8(4), "guardian-migrate");
        thread.setDaemon(true);
        thread.setPriority(1);
        thread.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6, types: [float[]] */
    public static void P() {
        ArrayList<String> arrayList;
        String strOptString;
        List list;
        ?? nu1;
        Object nu2;
        s();
        C0457Ej2 c0457Ej2 = C0561Fj2.g;
        Context context = h;
        Context context2 = context == null ? null : context;
        if (context == null) {
            context = null;
        }
        C0561Fj2 c0561Fj2H = c0457Ej2.h(context2, C0457Ej2.j(context));
        if (c0561Fj2H == null) {
            return;
        }
        synchronized (j) {
            try {
                ArrayList arrayList2 = k;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (!R((JSONObject) obj).equals(c0561Fj2H.d)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((JSONObject) it.next()).optString("name"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i2 = 0;
        for (String str : arrayList) {
            s();
            synchronized (j) {
                JSONObject jSONObject = (JSONObject) AbstractC6552oM.L(D(str), k);
                strOptString = jSONObject != null ? jSONObject.optString("id") : null;
            }
            if (strOptString == null) {
                list = Q50.O;
            } else {
                File[] fileArrListFiles = k(strOptString).listFiles();
                List listK = fileArrListFiles != null ? AbstractC0450Ei.K(fileArrListFiles, new O92(19)) : null;
                if (listK == null) {
                    listK = Q50.O;
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = listK.iterator();
                while (it2.hasNext()) {
                    try {
                        byte[] bArrK = AbstractC3946ed0.k((File) it2.next());
                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrK).order(ByteOrder.LITTLE_ENDIAN);
                        int length = bArrK.length / 2;
                        nu1 = new float[length];
                        for (int i3 = 0; i3 < length; i3++) {
                            nu1[i3] = byteBufferOrder.getShort() / 32768.0f;
                        }
                    } catch (Throwable th2) {
                        nu1 = new NU1(th2);
                    }
                    boolean z2 = nu1 instanceof NU1;
                    ?? r10 = nu1;
                    if (z2) {
                        r10 = 0;
                    }
                    float[] fArr = (float[]) r10;
                    if (fArr != null) {
                        arrayList4.add(fArr);
                    }
                }
                list = arrayList4;
            }
            if (list.size() >= 3) {
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    try {
                        nu2 = c0561Fj2H.e((float[]) it3.next());
                    } catch (Throwable th3) {
                        nu2 = new NU1(th3);
                    }
                    if (nu2 instanceof NU1) {
                        nu2 = null;
                    }
                    float[] fArr2 = (float[]) nu2;
                    if (fArr2 != null) {
                        arrayList5.add(fArr2);
                    }
                }
                if (arrayList5.size() >= 3) {
                    synchronized (j) {
                        int iD = D(str);
                        if (iD >= 0) {
                            ArrayList arrayList6 = new ArrayList(C6536oI.W(arrayList5));
                            t0((JSONObject) k.get(iD), arrayList6);
                            ((JSONObject) k.get(iD)).put("model", c0561Fj2H.d);
                            l.set(iD, arrayList6);
                            Z();
                            i0();
                            j();
                            b0();
                            f0();
                            i2++;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        if (i2 > 0) {
            o0("GUARDIAN moved " + i2 + " profile(s) to " + c0561Fj2H.d);
        }
    }

    public static String Q(String str) {
        String strR;
        s();
        synchronized (j) {
            JSONObject jSONObject = (JSONObject) AbstractC6552oM.L(D(str), k);
            strR = jSONObject != null ? R(jSONObject) : null;
        }
        return strR;
    }

    public static String R(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("model", "");
        return AbstractC8011tn2.o(strOptString) ? C0561Fj2.h.a() : strOptString;
    }

    public static boolean S() {
        if (!i) {
            return false;
        }
        C0457Ej2 c0457Ej2 = C0561Fj2.g;
        List list = C0561Fj2.j;
        Context context = h;
        if (context == null) {
            context = null;
        }
        ArrayList<C1185Lj2> arrayListD0 = AbstractC6552oM.d0(C0457Ej2.j(context), list);
        if (!arrayListD0.isEmpty()) {
            for (C1185Lj2 c1185Lj2 : arrayListD0) {
                C0457Ej2 c0457Ej3 = C0561Fj2.g;
                Context context2 = h;
                if (context2 == null) {
                    context2 = null;
                }
                if (c0457Ej3.c(context2, c1185Lj2) == 1) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void T(String str, String str2) {
        if (AbstractC8011tn2.o(str) || AbstractC8011tn2.o(str2)) {
            return;
        }
        File fileK = k(str);
        File fileK2 = k(str2);
        File[] fileArrListFiles = fileK.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                File file2 = new File(fileK2, file.getName());
                if (!file2.exists() && !file.renameTo(file2)) {
                    try {
                        AbstractC3946ed0.g(file, file2, false, 6);
                        file.delete();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        File[] fileArrListFiles2 = fileK2.listFiles();
        List listK = fileArrListFiles2 != null ? AbstractC0450Ei.K(fileArrListFiles2, new O92(20)) : null;
        if (listK == null) {
            listK = Q50.O;
        }
        if (listK.size() > 12) {
            Iterator it = AbstractC6552oM.l0(listK, listK.size() - 12).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        m(str);
    }

    public static String U(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        String str2 = (String) c.get(lowerCase);
        if (str2 != null) {
            lowerCase = str2;
        }
        return d.contains(lowerCase) ? lowerCase : "guest";
    }

    public static EnumC8410vH2 V(String str) {
        Object nu1;
        EnumC8410vH2 enumC8410vH2;
        String strH;
        C8166uN2 c8166uN2L = l();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = jCurrentTimeMillis - Q <= 8000 ? b0 : 5;
        long j2 = v > 0 ? jCurrentTimeMillis - v : -1L;
        boolean zF = F();
        boolean z2 = false;
        boolean z3 = F() && y();
        if (F() && S()) {
            z2 = true;
        }
        boolean z4 = c8166uN2L.d;
        int i3 = c8166uN2L.e;
        String str2 = c8166uN2L.b;
        try {
            C0442Eg c0442Eg = C0442Eg.a;
            nu1 = Boolean.valueOf(C0442Eg.b.d());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        boolean zB = c8166uN2L.b();
        if (!zF) {
            enumC8410vH2 = zBooleanValue ? EnumC8410vH2.APP_LOCK_GUARDIAN_OFF : EnumC8410vH2.GUARDIAN_OFF;
        } else if (!z3) {
            enumC8410vH2 = EnumC8410vH2.NO_OWNER_VOICE;
        } else if (z2 || i2 == 4) {
            enumC8410vH2 = EnumC8410vH2.NO_RECOGNITION;
        } else {
            enumC8410vH2 = EnumC8410vH2.NOT_JUDGED;
            if (i2 != 5 && i2 != 3 && z4 && j2 >= 0 && j2 <= 8000) {
                enumC8410vH2 = EnumC8410vH2.NOT_OWNER;
                if (i3 != 3) {
                    if (i3 != 1) {
                        enumC8410vH2 = EnumC8410vH2.NOT_SURE;
                    } else if (str2.equals("boss")) {
                        enumC8410vH2 = EnumC8410vH2.OWNER;
                    } else if (zB) {
                        enumC8410vH2 = EnumC8410vH2.TWINS;
                    }
                }
            }
        }
        String str3 = enumC8410vH2.O;
        String lowerCase = AbstractC7055qD2.n(i2).toLowerCase(Locale.ROOT);
        String str4 = c8166uN2L.b;
        int i4 = c8166uN2L.e;
        String str5 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c8166uN2L.c)}, 1));
        boolean z5 = c8166uN2L.d;
        String str6 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(q)}, 1));
        C8434vN2 c8434vN2 = c8166uN2L.g;
        if (c8434vN2 == null || (strH = AbstractC1329Mu.h(" tie=", c8434vN2.a())) == null) {
            strH = "";
        }
        StringBuilder sbC = AbstractC2868ab2.c(str, " why=", str3, " judged=", lowerCase);
        sbC.append(" role=");
        sbC.append(str4);
        sbC.append(" conf=");
        sbC.append(AbstractC7055qD2.v(i4));
        sbC.append(" score=");
        sbC.append(str5);
        sbC.append(" fresh=");
        sbC.append(z5);
        PU1.h(sbC, " age_ms=", j2, " bar=");
        sbC.append(str6);
        sbC.append(strH);
        o0(sbC.toString());
        return enumC8410vH2;
    }

    public static C5911ly1 W(String str) {
        int size;
        s();
        synchronized (j) {
            int iD = D(str);
            size = iD < 0 ? 0 : ((List) l.get(iD)).size();
        }
        return new C5911ly1(Integer.valueOf(size), 10);
    }

    public static boolean X() {
        return V("GUARD private-proof") == EnumC8410vH2.OWNER;
    }

    public static ArrayList Y(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("embeddings");
        if (jSONArrayOptJSONArray2 != null) {
            int length = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONArray(i2);
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    int length2 = jSONArrayOptJSONArray3.length();
                    float[] fArr = new float[length2];
                    for (int i3 = 0; i3 < length2; i3++) {
                        fArr[i3] = (float) jSONArrayOptJSONArray3.getDouble(i3);
                    }
                    arrayList.add(fArr);
                }
            }
        }
        if (arrayList.isEmpty() && (jSONArrayOptJSONArray = jSONObject.optJSONArray("embedding")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length3 = jSONArrayOptJSONArray.length();
            float[] fArr2 = new float[length3];
            for (int i4 = 0; i4 < length3; i4++) {
                fArr2[i4] = (float) jSONArrayOptJSONArray.getDouble(i4);
            }
            arrayList.add(fArr2);
        }
        return arrayList;
    }

    public static void Z() {
        ZB0 zb0E = AbstractC6820pM.e(l);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0E, 10));
        YB0 it = zb0E.iterator();
        while (it.Q) {
            int iA = it.a();
            LZ1 lz1B = null;
            if (i) {
                C8128uE0 c8128uE0 = LZ1.d;
                Context context = h;
                lz1B = C8128uE0.b(context != null ? context : null, R((JSONObject) k.get(iA)));
            }
            Iterable iterable = (Iterable) l.get(iA);
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(lz1B != null ? lz1B.a((float[]) it2.next()) : new float[0]);
            }
            arrayList.add(new ArrayList(arrayList2));
        }
        m = new ArrayList(arrayList);
    }

    public static int a(C9238yN2 c9238yN2) {
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c9238yN2) {
            try {
                if (jCurrentTimeMillis - V >= 3000) {
                    C++;
                    V = jCurrentTimeMillis;
                }
                i2 = C;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public static boolean a0() {
        Set setT0;
        s();
        synchronized (j) {
            try {
                ZB0 zb0E = AbstractC6820pM.e(k);
                ArrayList arrayList = new ArrayList();
                YB0 it = zb0E.iterator();
                while (it.Q) {
                    Object next = it.next();
                    List list = (List) AbstractC6552oM.L(((Number) next).intValue(), l);
                    if (list != null && (!list.isEmpty())) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(R((JSONObject) k.get(((Number) it2.next()).intValue())));
                }
                setT0 = AbstractC6552oM.t0(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        Set<String> set = setT0;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            for (String str : set) {
                C0457Ej2 c0457Ej2 = C0561Fj2.g;
                Context context = h;
                if (context == null) {
                    context = null;
                }
                if (C0457Ej2.e(context, str) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public static void b0() {
        ?? nu1;
        if (i) {
            try {
                ArrayList arrayListA = Gf3.a(s0());
                nu1 = new ArrayList();
                for (Object obj : arrayListA) {
                    C7638sP2 c7638sP2 = (C7638sP2) obj;
                    if (!AbstractC2894ag3.b(c7638sP2.a.c, c7638sP2.b.c)) {
                        nu1.add(obj);
                    }
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Q50 q50 = Q50.O;
            boolean z2 = nu1 instanceof NU1;
            ?? r2 = nu1;
            if (z2) {
                r2 = q50;
            }
            List<C7638sP2> list = (List) r2;
            List list2 = H;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((C7638sP2) it.next()).a());
            }
            Set setT0 = AbstractC6552oM.t0(arrayList);
            for (C7638sP2 c7638sP3 : list) {
                if (!setT0.contains(c7638sP3.a())) {
                    C7370rP2 c7370rP2 = c7638sP3.b;
                    int i2 = c7370rP2.d;
                    C7370rP2 c7370rP3 = c7638sP3.a;
                    int i3 = c7370rP3.d;
                    String str = (i2 > i3 ? c7370rP2 : c7370rP3).c;
                    if (i2 > i3) {
                        c7370rP2 = c7370rP3;
                    }
                    String str2 = c7370rP2.c;
                    String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7638sP3.b())}, 1));
                    StringBuilder sbN = AbstractC0094Ax.n("GUARD twins a=", str, " b=", str2, " share=");
                    sbN.append(str3);
                    o0(sbN.toString());
                }
            }
            H = list;
        }
    }

    public static int c(int i2, String str, ArrayList arrayList) throws JSONException {
        ArrayList arrayList2 = new ArrayList(C6536oI.W(AbstractC6552oM.c0(arrayList, (Collection) l.get(i2))));
        t0((JSONObject) k.get(i2), arrayList2);
        ((JSONObject) k.get(i2)).put("model", str);
        l.set(i2, arrayList2);
        Z();
        i0();
        j();
        b0();
        f0();
        return arrayList2.size();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    public static String c0(String str, String str2, String str3) {
        int i2;
        String strF;
        String str4;
        Set set = AbstractC8277un0.a;
        String lowerCase = AbstractC5868ln2.s0(str3).toString().toLowerCase(Locale.ROOT);
        int iHashCode = lowerCase.hashCode();
        String str5 = "";
        if (iHashCode != -284840886) {
            if (iHashCode != -21437972) {
                if (iHashCode == 0 && lowerCase.equals("")) {
                    i2 = 3;
                }
            } else if (lowerCase.equals("blocked")) {
                i2 = 1;
            }
            i2 = 2;
        } else if (lowerCase.equals("unknown")) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        if (!(!AbstractC8011tn2.o(str2)) || str2.equals("Unknown")) {
            str2 = "aap";
        }
        int iC = AbstractC0094Ax.C(i2);
        if (iC == 0) {
            strF = AbstractC6079mb1.f("[Voice Guardian] '", str2, "' BLOCKED hai. '", str, "' bilkul mat chalao.");
        } else if (iC == 1) {
            strF = NK.h(AbstractC0094Ax.n("[Voice Guardian] Is aawaz ('", str2, "', role=", str3, ") ko '"), str, "' chalane ki ijazat nahi. Tool MAT chalao.");
        } else {
            if (iC != 2) {
                throw new C6288nN();
            }
            strF = AbstractC6079mb1.e("[Voice Guardian] Ye awaaz pehchani nahi gayi (role=unknown), isliye '", str, "' nahi chalega. Tool MAT chalao.");
        }
        int iC2 = AbstractC0094Ax.C(i2);
        if (iC2 == 0) {
            str4 = "Nahi.";
        } else if (iC2 == 1) {
            str4 = "Permission nahi.";
        } else {
            if (iC2 != 2) {
                throw new C6288nN();
            }
            str4 = "Awaaz nahi pehchani.";
        }
        String strE = AbstractC6079mb1.e("Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: '", str4, "'");
        int iC3 = AbstractC0094Ax.C(i2);
        if (iC3 != 0) {
            if (iC3 == 1) {
                str5 = "Iske BAAD user khud pooche (kyun, kaun si permission, kahan se doon) tabhi, ek hi line: 'Voice Guardian me is awaaz ko ye kaam allowed nahi hai, phone ke maalik se kaho.'";
            } else {
                if (iC3 != 2) {
                    throw new C6288nN();
                }
                str5 = "Iske BAAD user khud pooche (kyun, kaun si permission, kahan se doon) tabhi, ek hi line: 'Voice Guardian ne tumhari awaaz nahi pehchani, isliye roka. Settings, Advanced, Voice Guardian me apni awaaz dobara record kar lo.'";
            }
        }
        List listI = AbstractC6820pM.i(strF, strE, str5, "Ye rok Voice Guardian ki hai, awaaz ki wajah se: Accessibility, app permissions ya phone ki kisi setting ko on karne ko KABHI mat bolo, aur unhe check karne ke liye koi tool mat chalao.");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }

    public static void d() {
        s();
        boolean z2 = o;
        o = true;
        B = 0L;
        C = 0;
        j();
        z = 0L;
        Z = false;
        j0();
        if (z2) {
            return;
        }
        try {
            InterfaceC0035Ai0 interfaceC0035Ai0 = N;
            if (interfaceC0035Ai0 != null) {
                interfaceC0035Ai0.a();
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean d0(String str) {
        boolean z2;
        s();
        synchronized (j) {
            try {
                int iD = D(str);
                if (iD < 0) {
                    return false;
                }
                String strOptString = ((JSONObject) k.get(iD)).optString("id");
                m(strOptString);
                k.remove(iD);
                l.remove(iD);
                if (iD < m.size()) {
                    m.remove(iD);
                }
                i0();
                j();
                if (!AbstractC8011tn2.o(strOptString)) {
                    Set set = I;
                    synchronized (set) {
                        Iterator it = set.iterator();
                        z2 = false;
                        while (it.hasNext()) {
                            if (AbstractC5868ln2.d0((String) it.next(), new char[]{'|'}, 0, 6).contains(strOptString)) {
                                it.remove();
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        j0();
                    }
                }
                b0();
                f0();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean e(String str, JSONObject jSONObject) {
        if (str.equals("set_touch_guard") && jSONObject != null) {
            C8930xD2 c8930xD2 = C8930xD2.a;
            Boolean boolValueOf = jSONObject.has("on") ? Boolean.valueOf(jSONObject.optBoolean("on")) : null;
            Boolean boolValueOf2 = jSONObject.has("god_mode") ? Boolean.valueOf(jSONObject.optBoolean("god_mode")) : null;
            Boolean bool = Boolean.FALSE;
            if (!AbstractC2894ag3.b(boolValueOf, bool) && !AbstractC2894ag3.b(boolValueOf2, bool)) {
                return true;
            }
        }
        return false;
    }

    public static int e0(String str) {
        if (f.contains(str)) {
            return 100;
        }
        if (e.contains(str)) {
            return 10;
        }
        return g.contains(str) ? 70 : 40;
    }

    public static String f() {
        String str = p;
        return AbstractC8011tn2.o(str) ? "Boss" : str;
    }

    public static void f0() {
        synchronized (J) {
            C0991Jn0 c0991Jn0 = K;
            ((C8791wi) c0991Jn0.Q).clear();
            c0991Jn0.R = "";
            L = 0;
        }
        if (i) {
            h0();
        }
    }

    public static boolean g() {
        String string = AbstractC5868ln2.s0(y).toString();
        boolean z2 = false;
        if (string.length() == 0) {
            return false;
        }
        synchronized (j) {
            try {
                ArrayList<JSONObject> arrayList = k;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    for (JSONObject jSONObject : arrayList) {
                        if (AbstractC8011tn2.n(AbstractC5868ln2.s0(jSONObject.optString("name")).toString(), string) && AbstractC2894ag3.b(jSONObject.optString("role"), "boss")) {
                            z2 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static void g0(String str, float[] fArr) {
        String strOptString;
        Object nu1;
        s();
        if (fArr.length < 8000) {
            return;
        }
        synchronized (j) {
            JSONObject jSONObject = (JSONObject) AbstractC6552oM.L(D(str), k);
            strOptString = jSONObject != null ? jSONObject.optString("id") : null;
        }
        if (strOptString == null) {
            return;
        }
        try {
            File fileK = k(strOptString);
            File file = new File(fileK, System.currentTimeMillis() + ".pcm");
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(fArr.length * 2).order(ByteOrder.LITTLE_ENDIAN);
            for (float f2 : fArr) {
                byteBufferOrder.putShort((short) (AbstractC9316yf3.h(f2, -1.0f, 1.0f) * 32767.0f));
            }
            AbstractC3946ed0.p(file, byteBufferOrder.array());
            File[] fileArrListFiles = fileK.listFiles();
            List listK = fileArrListFiles != null ? AbstractC0450Ei.K(fileArrListFiles, new O92(21)) : null;
            if (listK == null) {
                listK = Q50.O;
            }
            if (listK.size() > 12) {
                Iterator it = AbstractC6552oM.l0(listK, listK.size() - 12).iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            o0("GUARDIAN clip save failed ".concat(thA.getClass().getSimpleName()));
        }
    }

    public static String h(int i2, String str) {
        String strF = f();
        if (AbstractC7055qD2.a(i2)) {
            return AbstractC6079mb1.e("[Voice Guardian] Guard mode ON, awaaz ", strF, " ki confirm nahi hui (koi ajnabi nahi). Koi tool mat chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan nahi paayi.'");
        }
        if (!(!AbstractC8011tn2.o(str)) || str.equals("Unknown")) {
            str = "Ajnabi";
        }
        return NK.h(AbstractC0094Ax.n("[Voice Guardian — INTRUDER ALERT] Guard mode ON, ", strF, " yahan nahi hai, anjaan aawaz ('", str, "'). Koi tool mat chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: '"), strF, " ka phone hai. Door raho.'");
    }

    public static void h0() {
        String string;
        synchronized (J) {
            string = new JSONObject().put("kinds", AbstractC6552oM.Q((C8791wi) K.Q, "", null, null, C3169bi0.m0, 30)).put("tie_with", (String) K.R).put("bar", q).toString();
        }
        try {
            Bb3.o(new File(n(), "health.json"), string);
        } catch (Throwable unused) {
        }
    }

    public static void i(String str) {
        String strOptString;
        s();
        synchronized (j) {
            JSONObject jSONObject = (JSONObject) AbstractC6552oM.L(D(str), k);
            strOptString = jSONObject != null ? jSONObject.optString("id") : null;
        }
        if (strOptString == null) {
            return;
        }
        m(strOptString);
    }

    public static void i0() {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = k.iterator();
            while (it.hasNext()) {
                jSONArray.put((JSONObject) it.next());
            }
            if (Bb3.o(new File(n(), "profiles.json"), new JSONObject().put("profiles", jSONArray).put("updated_at", System.currentTimeMillis()).toString())) {
                return;
            }
            o0("GUARDIAN profiles.json write failed — previous file kept");
        } catch (Exception unused) {
        }
    }

    public static void j() {
        E = "";
        F = 0L;
    }

    public static void j0() {
        try {
            JSONObject jSONObjectPut = new JSONObject().put("enabled", n).put("armed", o).put("boss_name", p).put("threshold", q).put("threshold_epoch", 3).put("listen_mode", r).put("bar_capped_from", M);
            JSONArray jSONArray = new JSONArray();
            Set set = I;
            synchronized (set) {
                Iterator it = AbstractC6552oM.j0(set).iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            if (Bb3.o(new File(n(), "state.json"), jSONObjectPut.put("twins_kept", jSONArray).toString())) {
                return;
            }
            o0("GUARDIAN state.json write failed — previous file kept");
        } catch (Exception unused) {
        }
    }

    public static File k(String str) {
        File fileN = n();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                sb.append(cCharAt);
            }
        }
        File file = new File(fileN, "clips/".concat(sb.toString()));
        file.mkdirs();
        return file;
    }

    public static void k0(boolean z2) {
        s();
        boolean z3 = n;
        n = z2;
        j0();
        if (z3 != z2) {
            try {
                InterfaceC0035Ai0 interfaceC0035Ai0 = N;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static C8166uN2 l() {
        boolean z2 = v > 0 && System.currentTimeMillis() - v < 10000 && R <= v;
        String str = s;
        if (AbstractC8011tn2.o(str)) {
            str = "Unknown";
        }
        String str2 = str;
        String str3 = t;
        if (AbstractC8011tn2.o(str3)) {
            str3 = "unknown";
        }
        return new C8166uN2(str2, str3, u, z2, a0, w, T);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String l0(String str) {
        s();
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        String str2 = "boss";
        switch (lowerCase.hashCode()) {
            case -1313720692:
                if (!lowerCase.equals("only me")) {
                    str2 = null;
                }
                break;
            case -1039745817:
                if (!lowerCase.equals("normal")) {
                    str2 = null;
                } else {
                    str2 = "everyone";
                }
                break;
            case -1012207036:
                if (!lowerCase.equals("onlyme")) {
                    str2 = null;
                }
                break;
            case 0:
                if (!lowerCase.equals("")) {
                    str2 = null;
                } else {
                    str2 = "everyone";
                }
                break;
            case 3480:
                if (!lowerCase.equals("me")) {
                    str2 = null;
                }
                break;
            case 96673:
                if (!lowerCase.equals("all")) {
                    str2 = null;
                } else {
                    str2 = "everyone";
                }
                break;
            case 109935:
                if (!lowerCase.equals("off")) {
                    str2 = null;
                } else {
                    str2 = "everyone";
                }
                break;
            case 113620:
                if (!lowerCase.equals("sab")) {
                    str2 = null;
                } else {
                    str2 = "everyone";
                }
                break;
            case 3029869:
                if (!lowerCase.equals("boss")) {
                    str2 = null;
                }
                break;
            case 3347911:
                if (!lowerCase.equals("mera")) {
                    str2 = null;
                }
                break;
            case 106164915:
                if (!lowerCase.equals("owner")) {
                    str2 = null;
                }
                break;
            case 109192242:
                if (!lowerCase.equals("sabki")) {
                    str2 = null;
                } else {
                    str2 = "everyone";
                }
                break;
            case 281977195:
                if (!lowerCase.equals("everyone")) {
                    str2 = null;
                } else {
                    str2 = "everyone";
                }
                break;
            case 1956586179:
                if (!lowerCase.equals("sirf boss")) {
                    str2 = null;
                }
                break;
            case 1968591952:
                if (!lowerCase.equals("sirf-boss")) {
                    str2 = null;
                }
                break;
            default:
                str2 = null;
                break;
        }
        if (str2 == null) {
            return null;
        }
        r = str2;
        j0();
        return str2;
    }

    public static void m(String str) {
        if (AbstractC8011tn2.o(str)) {
            return;
        }
        try {
            AbstractC3946ed0.h(k(str));
        } catch (Throwable unused) {
        }
    }

    public static void m0(float f2) {
        s();
        q = AbstractC9316yf3.h(f2, 0.1f, 0.55f);
        M = 0.0f;
        j();
        j0();
        f0();
    }

    public static File n() {
        Context context = h;
        if (context == null) {
            context = null;
        }
        File file = new File(context.getFilesDir(), "voice_guardian");
        file.mkdirs();
        return file;
    }

    public static void n0(C11 c11) {
        Y = c11;
    }

    public static void o() {
        s();
        boolean z2 = o;
        o = false;
        B = 0L;
        C = 0;
        j0();
        if (z2) {
            try {
                InterfaceC0035Ai0 interfaceC0035Ai0 = N;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void o0(String str) {
        try {
            AbstractC3806e6.c(str);
        } catch (Throwable unused) {
        }
    }

    public static String p() {
        Object next;
        String str = null;
        if (!i) {
            return null;
        }
        synchronized (j) {
            if (!k.isEmpty()) {
                Iterator it = AbstractC3137bb3.o(new C4374gD(k, 2)).entrySet().iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                        do {
                            Object next2 = it.next();
                            int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                            if (iIntValue < iIntValue2) {
                                next = next2;
                                iIntValue = iIntValue2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    str = (String) entry.getKey();
                }
            }
        }
        return str;
    }

    public static void p0(String str, C7630sN2 c7630sN2, String str2) {
        String strH;
        if (AbstractC2894ag3.b(str2, "off") || AbstractC2894ag3.b(str2, "no_boss")) {
            return;
        }
        C8166uN2 c8166uN2L = l();
        boolean z2 = c7630sN2.a;
        String str3 = c8166uN2L.b;
        int i2 = c8166uN2L.e;
        String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c8166uN2L.c)}, 1));
        boolean z3 = c8166uN2L.d;
        String str5 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(q)}, 1));
        String str6 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(A())}, 1));
        boolean z4 = o;
        int iE0 = e0(str);
        C8434vN2 c8434vN2 = c8166uN2L.g;
        if (c8434vN2 == null || (strH = AbstractC1329Mu.h(" tie=", c8434vN2.a())) == null) {
            strH = "";
        }
        StringBuilder sb = new StringBuilder("GUARD gate tool=");
        sb.append(str);
        sb.append(" allow=");
        sb.append(z2);
        sb.append(" why=");
        AbstractC0707Gu0.p(sb, str2, " role=", str3, " conf=");
        sb.append(AbstractC7055qD2.v(i2));
        sb.append(" score=");
        sb.append(str4);
        sb.append(" fresh=");
        sb.append(z3);
        sb.append(" bar=");
        sb.append(str5);
        sb.append(" hold=");
        sb.append(str6);
        sb.append(" armed=");
        sb.append(z4);
        sb.append(" need=");
        sb.append(iE0);
        sb.append(strH);
        o0(sb.toString());
    }

    public static String q(String str) {
        String string;
        String lowerCase = (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
        return AbstractC2894ag3.b(lowerCase, "boss") ? true : AbstractC2894ag3.b(lowerCase, "trusted") ? "boss" : "everyone";
    }

    public static int q0(String str) {
        Integer num;
        if (AbstractC2894ag3.b(str, "unknown") || (num = (Integer) b.get(str)) == null) {
            return 10;
        }
        return num.intValue();
    }

    public static C5911ly1 r(String str, String str2, List list, String str3, float f2, String str4) {
        s();
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            string = "Someone";
        }
        String strU = U(str2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((float[]) obj).length == 0)) {
                arrayList.add(obj);
            }
        }
        List listL0 = AbstractC6552oM.l0(arrayList, 10);
        synchronized (j) {
            try {
                JSONObject jSONObjectPut = new JSONObject().put("id", "vp_" + System.currentTimeMillis()).put("name", string).put("role", strU).put("threshold", f2).put("model", str3).put("created_at", System.currentTimeMillis()).put("note", str4);
                t0(jSONObjectPut, listL0);
                int iD = D(string);
                if (iD >= 0) {
                    jSONObjectPut.put("id", ((JSONObject) k.get(iD)).optString("id", jSONObjectPut.optString("id")));
                    k.set(iD, jSONObjectPut);
                    l.set(iD, new ArrayList(listL0));
                } else {
                    k.add(jSONObjectPut);
                    l.add(new ArrayList(listL0));
                }
                if (strU.equals("boss")) {
                    p = string;
                    j0();
                }
                Z();
                i0();
                j();
                b0();
                f0();
            } catch (Throwable th) {
                throw th;
            }
        }
        listL0.size();
        return new C5911ly1(string, strU);
    }

    public static List r0() {
        if (!i) {
            return Q50.O;
        }
        List<C7638sP2> list = H;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        for (C7638sP2 c7638sP2 : list) {
            C7370rP2 c7370rP2 = c7638sP2.b;
            int i2 = c7370rP2.d;
            C7370rP2 c7370rP3 = c7638sP2.a;
            int i3 = c7370rP3.d;
            String str = (i2 > i3 ? c7370rP2 : c7370rP3).b;
            String str2 = (i2 > i3 ? c7370rP2 : c7370rP3).c;
            String str3 = (i2 > i3 ? c7370rP3 : c7370rP2).b;
            if (i2 > i3) {
                c7370rP2 = c7370rP3;
            }
            arrayList.add(new C8702wN2(str, str2, str3, c7370rP2.c, c7638sP2.b(), I.contains(c7638sP2.a())));
        }
        return arrayList;
    }

    public static void s() {
        if (!i) {
            throw new IllegalStateException("VoiceGuardian.init() not called".toString());
        }
    }

    public static ArrayList s0() {
        ZB0 zb0E = AbstractC6820pM.e(k);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0E, 10));
        YB0 it = zb0E.iterator();
        while (it.Q) {
            int iA = it.a();
            JSONObject jSONObject = (JSONObject) k.get(iA);
            String strOptString = jSONObject.optString("role", "guest");
            String strOptString2 = jSONObject.optString("id");
            String strOptString3 = jSONObject.optString("name");
            int iQ0 = q0(strOptString);
            String strR = R(jSONObject);
            ArrayList arrayList2 = l;
            arrayList.add(new C7370rP2(strOptString2, strOptString3, strOptString, iQ0, strR, (List) ((iA < 0 || iA > AbstractC6820pM.f(arrayList2)) ? new ArrayList() : arrayList2.get(iA)), jSONObject.optLong("created_at", 0L)));
        }
        return arrayList;
    }

    public static boolean t(String str, JSONObject jSONObject) {
        String strW = w(str, jSONObject);
        if (W.contains(strW) || e0(strW) >= 100 || U.contains(strW) || !F() || !y() || !o) {
            return false;
        }
        C8166uN2 c8166uN2L = l();
        boolean z2 = o;
        boolean z3 = c8166uN2L.d;
        int i2 = c8166uN2L.e;
        boolean zG = g();
        boolean zB = c8166uN2L.b();
        if (z2 && z3) {
            return (i2 == 4 || zB) && zG;
        }
        return false;
    }

    public static void t0(JSONObject jSONObject, List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float[] fArr = (float[]) it.next();
            JSONArray jSONArray2 = new JSONArray();
            for (float f2 : fArr) {
                jSONArray2.put(f2);
            }
            jSONArray.put(jSONArray2);
        }
        jSONObject.put("embeddings", jSONArray);
        jSONObject.remove("embedding");
    }

    public static String w(String str, JSONObject jSONObject) {
        String string;
        if (!str.equals("set_listen_mode") || jSONObject == null) {
            return str;
        }
        Set set = C6931pl1.u;
        String strOptString = jSONObject.optString("mode");
        return AbstractC6552oM.B(C6931pl1.v, (strOptString == null || (string = AbstractC5868ln2.s0(strOptString).toString()) == null) ? null : string.toLowerCase(Locale.ROOT)) ? "listen_mode" : str;
    }

    public static String x() {
        if (!F()) {
            return "";
        }
        String strF = f();
        StringBuilder sb = new StringBuilder("\n\n## VOICE GUARDIAN — Maya ki awaaz-pehchaan security (SABSE UPAR priority)\n");
        ArrayList arrayListI = I();
        if (!arrayListI.isEmpty()) {
            sb.append("- Enrolled voices: ");
            sb.append(AbstractC6552oM.Q(arrayListI, ", ", null, null, C7091qM2.X, 30));
            sb.append(".\n");
        } else {
            sb.append("- Abhi koi voice enrolled nahi hai. " + strF + " keh sakte hain 'meri awaaz save karlo' — ");
            sb.append("tab `enroll_voice` (role=boss) se main unhe boss ke roop me enroll kar lungi.\n");
        }
        C8166uN2 c8166uN2L = l();
        if (c8166uN2L.d) {
            C8434vN2 c8434vN2 = c8166uN2L.g;
            if (c8434vN2 != null) {
                sb.append(AbstractC1329Mu.j(AbstractC0094Ax.n("- Abhi bol rahe hain: ", c8166uN2L.a, " YA ", c8434vN2.b, " (dono ki saved awaaz ek jaisi hai, isliye role="), c8166uN2L.b, ", match=", String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c8166uN2L.c)}, 1)), ").\n"));
            } else {
                String str = c8166uN2L.a;
                String str2 = c8166uN2L.b;
                String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c8166uN2L.c)}, 1));
                StringBuilder sbN = AbstractC0094Ax.n("- Abhi bol rahe hain: ", str, " (role=", str2, ", match=");
                sbN.append(str3);
                sbN.append(").\n");
                sb.append(sbN.toString());
            }
        }
        if (S()) {
            sb.append("- ⚠️ Voice model abhi phone pe download ho raha hai — tab tak awaaz-pehchaan nahi hogi, sab tools normal chalenge.");
            Context context = h;
            if (context == null) {
                context = null;
            }
            String str4 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_guardian_models", 0);
            if (!AbstractC2894ag3.b(sharedPreferences.getString("pending_notice_day", ""), str4)) {
                sharedPreferences.edit().putString("pending_notice_day", str4).apply();
                sb.append(" Pehli baat me " + strF + " ko ek line me bata do: \"voice model download ho raha hai, thodi der me pehchaan lungi\" — phir dobara zikr mat karo.");
            }
            sb.append("\n");
        }
        AbstractC2951au1.i("- Guard/Away mode: ", o ? "ARMED 🔴" : "off", ".\n", sb);
        if (AbstractC2894ag3.b(r, "boss")) {
            StringBuilder sbN2 = AbstractC0094Ax.n("- 🎧 LISTEN MODE: SIRF ", strF, " — mic filter ON hai: sirf ", strF, " ki pehchaani hui awaaz tum tak pahunchti hai, baaki sab ki awaaz system pehle hi drop kar deta hai. Isliye beech-beech me lambi chuppi normal hai — us par comment mat karo. ");
            sbN2.append(strF);
            sbN2.append(" bole 'sabki suno / normal karo' to `set_listen_mode` mode=everyone.\n");
            sb.append(sbN2.toString());
        } else {
            AbstractC2951au1.i("- Listen mode: everyone (sab sunayi dete hain). ", strF, " bole 'sirf meri suno / doston ki awaaz ignore karo' (jab aas-paas log baat kar rahe hon) to `set_listen_mode` mode=boss — phir doosri awaazein tum tak pahunchengi hi nahi.\n", sb);
        }
        sb.append("- Rules: (1) BOSS ki har baat maano — full control. (2) family = trusted, normal kaam theek, par voice-guardian admin (enroll/role/arm) sirf boss. (3) friend = sirf masti/info (music, youtube, weather, search). (4) guest/unknown = baat karo par phone/message/call wale tools mat chalao, politely boss ko bulane ko kaho. (5) blocked = thanda vyavhaar, kuch mat karo. Jab koi tool permission-gate se block ho (result me '[Voice Guardian]' aaye), result me diye 1-3 shabd hi bolo — koi explanation nahi, kabhi raw system text mat padho. 'Pehchan liya' / 'tum hi ho' / koi match % SIRF `whose_voice` ke result se bolo — bina tool ke kabhi nahi. Voice enroll/role/guard commands sirf BOSS se accept karo.\n- Guardian tools: `enroll_voice` (kisi ki awaaz save/role set karo — abhi jo bol raha hai uski aawaz se), `list_voices`, `remove_voice`, `set_voice_role`, `arm_guard`/`disarm_guard` (away/guard mode on-off), `whose_voice` (abhi kaun bol raha hai).\n");
        if (o) {
            AbstractC2951au1.i("- ⚠️ Guard ARMED: ", strF, " ke alawa koi anjaan aawaz sunayi de to ek baar politely warning do. Phone SIRF tab lock hota hai jab wo anjaan aawaz koi sensitive kaam (message/call/device control) karwane ki koshish kare — sirf awaaz sunne par kabhi lock mat karo.\n", sb);
        }
        return sb.toString();
    }

    public static boolean y() {
        boolean z2;
        s();
        synchronized (j) {
            try {
                ArrayList arrayList = k;
                z2 = false;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (AbstractC2894ag3.b(((JSONObject) it.next()).optString("role"), "boss")) {
                            z2 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static C1095Kn0 z() {
        C0679Gn0 c0679Gn0F;
        String str;
        synchronized (J) {
            c0679Gn0F = K.f();
            str = (String) K.R;
        }
        float f2 = q;
        int i2 = c0679Gn0F.a;
        int i3 = c0679Gn0F.b;
        int i4 = i2 + i3 + c0679Gn0F.c;
        int i5 = 1;
        if (i4 >= 40) {
            float f3 = i4;
            if (i3 / f3 >= 0.1499f) {
                i5 = 2;
            } else if (i2 / f3 < 0.5999f) {
                i5 = f2 > 0.405f ? 3 : 4;
            }
        }
        return new C1095Kn0(i5, c0679Gn0F, str);
    }

    public final C5911ly1 b(String str, String str2, List list, String str3, boolean z2) {
        C7638sP2 c7638sP2B;
        s();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ (((float[]) obj).length == 0)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return new C5911ly1(EnumC7362rN2.T, str);
        }
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            string = "Someone";
        }
        String str4 = string;
        synchronized (j) {
            int iD = D(str4);
            if (iD >= 0 && R((JSONObject) k.get(iD)).equals(str3)) {
                List list2 = (List) l.get(iD);
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!C6536oI.y((float[]) it.next(), list2, 0.35f)) {
                            o0("GUARDIAN add refused — take does not match the saved voice");
                            return new C5911ly1(EnumC7362rN2.S, ((JSONObject) k.get(iD)).optString("name", str4));
                        }
                    }
                }
                int iC = c(iD, str3, arrayList);
                o0("GUARDIAN added " + arrayList.size() + " print(s) -> " + iC);
                return new C5911ly1(EnumC7362rN2.P, ((JSONObject) k.get(iD)).optString("name", str4));
            }
            if (iD >= 0 || z2 || (c7638sP2B = Gf3.b(arrayList, str3, str4, s0())) == null) {
                return new C5911ly1(EnumC7362rN2.O, (String) r(str4, str2, arrayList, str3, 0.4f, "").O);
            }
            C7370rP2 c7370rP2 = c7638sP2B.a;
            int iD2 = D(c7370rP2.b);
            if (iD2 < 0 || !AbstractC2894ag3.b(c7370rP2.c, U(str2))) {
                o0("GUARD twins enrol a=" + c7370rP2.c + " b=" + U(str2) + " share=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7638sP2B.b())}, 1)));
                return new C5911ly1(EnumC7362rN2.R, c7370rP2.b);
            }
            int iC2 = c(iD2, str3, arrayList);
            o0("GUARDIAN enrol joined twin role=" + c7370rP2.c + " prints=" + iC2 + " share=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7638sP2B.b())}, 1)));
            return new C5911ly1(EnumC7362rN2.Q, c7370rP2.b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x009e -> B:33:0x00a0). Please report as a decompilation issue!!! */
    public final Object u(long j2, InterfaceC4174fU interfaceC4174fU) {
        C8970xN2 c8970xN2;
        C9238yN2 c9238yN2;
        Future futureB;
        Future future;
        C9238yN2 c9238yN3;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z2;
        int i2;
        Long l2;
        Object obj;
        Long l3;
        long jLongValue;
        if (interfaceC4174fU instanceof C8970xN2) {
            c8970xN2 = (C8970xN2) interfaceC4174fU;
            int i3 = c8970xN2.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8970xN2.Z = i3 - Integer.MIN_VALUE;
                c9238yN2 = this;
            } else {
                c9238yN2 = this;
                c8970xN2 = new C8970xN2(c9238yN2, interfaceC4174fU);
            }
        } else {
            c9238yN2 = this;
            c8970xN2 = new C8970xN2(c9238yN2, interfaceC4174fU);
        }
        Object obj2 = c8970xN2.X;
        XU xu = XU.O;
        int i4 = c8970xN2.Z;
        int i5 = 1;
        if (i4 == 0) {
            Gg3.i(obj2);
            if (!F() || !y()) {
                return Boolean.FALSE;
            }
            long j7 = v;
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1496Oj2 c1496Oj2 = C1496Oj2.u;
            if (c1496Oj2 == null || (futureB = c1496Oj2.b()) == null) {
                b0 = 4;
                Q = System.currentTimeMillis();
                return Boolean.FALSE;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            future = futureB;
            c9238yN3 = c9238yN2;
            j3 = jElapsedRealtime + j2;
            j4 = j7;
            j5 = jElapsedRealtime;
            j6 = jCurrentTimeMillis;
            if (!future.isDone() || SystemClock.elapsedRealtime() >= j3) {
                if (v > j4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i2 = 1;
                } else if (future.isDone()) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
                c9238yN3.getClass();
                b0 = i2;
                Q = System.currentTimeMillis();
                l2 = new Long(P);
                obj = null;
                if (l2.longValue() <= 0) {
                    l2 = null;
                }
                if (l2 != null) {
                    l3 = new Long(j6 - l2.longValue());
                    jLongValue = l3.longValue();
                    if (0 <= jLongValue && jLongValue < 15001) {
                        obj = l3;
                    }
                }
                String lowerCase = AbstractC7055qD2.n(i2).toLowerCase(Locale.ROOT);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j5;
                if (obj == null) {
                    obj = "-";
                }
                StringBuilder sbM = AbstractC0094Ax.m("GUARD fresh ", lowerCase, " waited=", jElapsedRealtime2);
                sbM.append("ms early_ms=");
                sbM.append(obj);
                o0(sbM.toString());
                return Boolean.valueOf(z2);
            }
            c8970xN2.R = c9238yN3;
            c8970xN2.S = future;
            c8970xN2.T = j4;
            c8970xN2.U = j6;
            c8970xN2.V = j5;
            c8970xN2.W = j3;
            c8970xN2.Z = i5;
            long j8 = j3;
            if (R03.b(30L, c8970xN2) == xu) {
                return xu;
            }
            j3 = j8;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = c8970xN2.W;
            j5 = c8970xN2.V;
            j6 = c8970xN2.U;
            j4 = c8970xN2.T;
            future = c8970xN2.S;
            c9238yN3 = c8970xN2.R;
            Gg3.i(obj2);
        }
        i5 = 1;
        if (future.isDone()) {
        }
        if (v > j4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            i2 = 1;
        } else if (future.isDone()) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        c9238yN3.getClass();
        b0 = i2;
        Q = System.currentTimeMillis();
        l2 = new Long(P);
        obj = null;
        if (l2.longValue() <= 0) {
            l2 = null;
        }
        if (l2 != null) {
            l3 = new Long(j6 - l2.longValue());
            jLongValue = l3.longValue();
            if (0 <= jLongValue) {
                obj = l3;
            }
        }
        String lowerCase2 = AbstractC7055qD2.n(i2).toLowerCase(Locale.ROOT);
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - j5;
        if (obj == null) {
            obj = "-";
        }
        StringBuilder sbM2 = AbstractC0094Ax.m("GUARD fresh ", lowerCase2, " waited=", jElapsedRealtime3);
        sbM2.append("ms early_ms=");
        sbM2.append(obj);
        o0(sbM2.toString());
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x0210  */
    /* JADX WARN: Code duplicated, block: B:148:0x0213  */
    /* JADX WARN: Code duplicated, block: B:149:0x0216  */
    /* JADX WARN: Code duplicated, block: B:151:0x021c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0249  */
    /* JADX WARN: Code duplicated, block: B:167:0x0255  */
    /* JADX WARN: Code duplicated, block: B:169:0x025e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0261 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x0263  */
    /* JADX WARN: Code duplicated, block: B:172:0x0266 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x0268  */
    /* JADX WARN: Code duplicated, block: B:174:0x026b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0276  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:189:0x02ea A[Catch: all -> 0x02f1, TRY_LEAVE, TryCatch #0 {all -> 0x02f1, blocks: (B:187:0x02e6, B:189:0x02ea), top: B:246:0x02e6 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:197:0x030e  */
    /* JADX WARN: Code duplicated, block: B:199:0x0323  */
    /* JADX WARN: Code duplicated, block: B:201:0x0327  */
    /* JADX WARN: Code duplicated, block: B:203:0x032d  */
    /* JADX WARN: Code duplicated, block: B:205:0x033f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0341  */
    /* JADX WARN: Code duplicated, block: B:208:0x0344  */
    /* JADX WARN: Code duplicated, block: B:211:0x0354  */
    /* JADX WARN: Code duplicated, block: B:213:0x0358  */
    /* JADX WARN: Code duplicated, block: B:214:0x0361  */
    /* JADX WARN: Code duplicated, block: B:216:0x0365  */
    /* JADX WARN: Code duplicated, block: B:217:0x0368  */
    /* JADX WARN: Code duplicated, block: B:219:0x0382  */
    /* JADX WARN: Code duplicated, block: B:222:0x0397  */
    /* JADX WARN: Code duplicated, block: B:224:0x039d  */
    /* JADX WARN: Code duplicated, block: B:225:0x039f  */
    /* JADX WARN: Code duplicated, block: B:228:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:229:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:232:0x03af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:236:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:239:0x03ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0112  */
    /* JADX WARN: Code duplicated, block: B:78:0x014d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0155  */
    public final C7630sN2 v(String str, JSONObject jSONObject) {
        boolean z2;
        boolean z3;
        boolean z4;
        String str2;
        C5911ly1 c5911ly1;
        int iQ0;
        int iE0;
        C8434vN2 c8434vN2;
        boolean z5;
        int iA;
        String strC0;
        C5911ly1 c5911ly2;
        String strC1;
        String str3;
        String str4;
        boolean zH;
        String strE;
        String str5;
        int i2;
        String strE2;
        boolean zA0;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        String str6;
        C8434vN2 c8434vN3;
        String strW = w(str, jSONObject);
        boolean z6 = true;
        if (W.contains(strW)) {
            return new C7630sN2(null, true, false);
        }
        if (e(strW, jSONObject)) {
            if (F() && y()) {
                p0(strW, new C7630sN2(null, true, false), "arm_only");
            }
            return new C7630sN2(null, true, false);
        }
        if (!F()) {
            c5911ly1 = new C5911ly1(new C7630sN2(null, true, false), "off");
        } else if (!y()) {
            c5911ly1 = new C5911ly1(new C7630sN2(null, true, false), "no_boss");
        } else if (S()) {
            if (!X) {
                X = true;
                o0("GUARDIAN model pending — gate open until it downloads");
            }
            c5911ly1 = new C5911ly1(new C7630sN2(null, true, false), "model_pending");
        } else {
            C8166uN2 c8166uN2L = l();
            if (!strW.equals("remove_voice") || jSONObject == null || (c8434vN3 = c8166uN2L.g) == null || !c8166uN2L.d || c8166uN2L.c()) {
                if (o || SystemClock.elapsedRealtime() >= z || !((c8166uN2L.e == 4 || c8166uN2L.b()) && g() && ((v == A || c8166uN2L.d) && e0(strW) < 100 && !U.contains(strW)))) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 && o && c8166uN2L.c()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j2 = v;
                    boolean z7 = o;
                    int i3 = c8166uN2L.e;
                    String str7 = c8166uN2L.b;
                    long j3 = j2 > 0 ? jCurrentTimeMillis - j2 : -1L;
                    int i4 = b0;
                    long j4 = jCurrentTimeMillis - Q;
                    boolean z8 = R > j2;
                    if (!z7 || !str7.equals("boss") || i3 != 1 || z8 || 0 > j3 || j3 >= 30001 || i4 != 2 || 0 > j4 || j4 >= 4001) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                } else {
                    z3 = false;
                }
                if (z2 && !z3 && o && c8166uN2L.c()) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j5 = v;
                    boolean z9 = o;
                    int i5 = c8166uN2L.e;
                    String str8 = c8166uN2L.b;
                    long j6 = j5 > 0 ? jCurrentTimeMillis2 - j5 : -1L;
                    int i6 = b0;
                    long j7 = jCurrentTimeMillis2 - Q;
                    boolean z10 = R > j5;
                    boolean z11 = e0(strW) >= 70;
                    if (!z9 || !z10 || z11 || !str8.equals("boss") || i5 != 1 || 0 > j6 || j6 >= 6001 || (!(i6 == 2 || i6 == 1) || 0 > j7 || j7 >= 4001)) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                } else {
                    z4 = false;
                }
                if (z2) {
                    str2 = "family";
                } else if (c8166uN2L.c() || z3 || z4) {
                    str2 = c8166uN2L.b;
                } else if (o) {
                    boolean z12 = c8166uN2L.d;
                    String str9 = c8166uN2L.b;
                    if (z12) {
                        if (AbstractC8011tn2.o(str9)) {
                            str9 = "unknown";
                        }
                        str2 = str9;
                    } else {
                        str2 = "unknown";
                    }
                } else {
                    c5911ly1 = new C5911ly1(new C7630sN2(null, true, false), "no_evidence");
                }
                iQ0 = q0(str2);
                iE0 = e0(strW);
                if (iQ0 >= iE0) {
                    C7630sN2 c7630sN2 = new C7630sN2(null, true, false);
                    if (z2) {
                        str6 = "face";
                    } else if (z3) {
                        str6 = "owner_turn";
                    } else if (z4) {
                        str6 = "owner_tail";
                    } else {
                        str6 = "trusted";
                    }
                    c5911ly1 = new C5911ly1(c7630sN2, str6);
                } else {
                    int i7 = c8166uN2L.e;
                    String str10 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c8166uN2L.c)}, 1));
                    boolean z13 = o;
                    StringBuilder sbN = AbstractC0094Ax.n("GUARD block tool=", strW, " role=", str2, " conf=");
                    sbN.append(AbstractC7055qD2.v(i7));
                    sbN.append(" score=");
                    sbN.append(str10);
                    sbN.append(" armed=");
                    sbN.append(z13);
                    sbN.append(" need=");
                    sbN.append(iE0);
                    sbN.append(" have=");
                    sbN.append(iQ0);
                    o0(sbN.toString());
                    if (c8166uN2L.c()) {
                        if (o && !Z && (c8166uN2L.e == 5 || !a0())) {
                            Z = true;
                            zA0 = a0();
                            try {
                                interfaceC0139Bi0 = Y;
                                if (interfaceC0139Bi0 != null) {
                                    interfaceC0139Bi0.k(Boolean.valueOf(zA0));
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        i2 = c8166uN2L.e;
                        String strF = f();
                        if (i2 == 5 && a0()) {
                            strE2 = AbstractC6079mb1.f("[Voice Guardian] Awaaz ", strF, " ki confirm nahi hui (guard mode ON). '", strW, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan nahi paayi.'");
                        } else {
                            strE2 = AbstractC6079mb1.e("[Voice Guardian] Awaaz-pehchan is phone pe chal nahi rahi, guard mode ON. '", strW, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan band hai — Settings.'");
                        }
                        c5911ly1 = new C5911ly1(new C7630sN2(strE2, false, false), "refused_unsure");
                    } else {
                        c8434vN2 = c8166uN2L.g;
                        if (c8434vN2 != null) {
                            if (c8166uN2L.b()) {
                                Set set = AbstractC8277un0.a;
                                str3 = c8434vN2.b;
                                if (q0(c8434vN2.c) < q0(c8434vN2.a)) {
                                    str4 = str3;
                                } else {
                                    str4 = null;
                                }
                                if (str4 == null) {
                                    str4 = c8166uN2L.a;
                                }
                                zH = H(c8166uN2L.a, c8434vN2.b);
                                if (AbstractC8011tn2.o(str4)) {
                                    str4 = "doosri";
                                }
                                if (zH) {
                                    strE = AbstractC6079mb1.e("\"", str4, " ki awaaz hatao\" bolo, ya Voice Guardian me hata do.");
                                } else {
                                    strE = "Voice Guardian me ek awaaz hata do.";
                                }
                                if (zH) {
                                    str5 = "";
                                } else {
                                    str5 = " User haan kahe to maya_settings action=open key=voice_guardian se wo page khol sakti ho.";
                                }
                                StringBuilder sbN2 = AbstractC0094Ax.n("[Voice Guardian] Boss ki saved awaaz aur '", str4, "' ki saved awaaz ek jaisi hai, isliye pakka nahi ki boss hi bol rahe hain, aur '", str4, "' ke bharose pe '");
                                AbstractC0707Gu0.p(sbN2, strW, "' nahi chalta. Tool MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Do saved awaazein ek jaisi hain. ", strE, "'");
                                strC1 = NK.h(sbN2, str5, " Ye rok Voice Guardian ki hai, awaaz ki wajah se: Accessibility, app permissions ya phone ki kisi setting ko on karne ko KABHI mat bolo, aur unhe check karne ke liye koi tool mat chalao.");
                            } else {
                                strC1 = c0(strW, c8166uN2L.a, str2);
                            }
                            c5911ly2 = new C5911ly1(new C7630sN2(strC1, false, false), "refused_tie");
                        } else {
                            if (e0(strW) >= 70) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (o) {
                                iA = a(this);
                            } else {
                                iA = C;
                            }
                            if (o || (!z5 && iA < 2)) {
                                z6 = false;
                            }
                            if (o || z6) {
                                strC0 = c0(strW, c8166uN2L.a, str2);
                            } else {
                                Set set2 = AbstractC8277un0.a;
                                strC0 = NK.h(AbstractC0094Ax.n("[Voice Guardian] Is aawaz ('", c8166uN2L.a, "', role=", str2, ") ko '"), strW, "' chalane ki ijazat nahi, guard mode ON. Tool MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Nahi. Agli baar lock.' Ye rok Voice Guardian ki hai, awaaz ki wajah se: Accessibility, app permissions ya phone ki kisi setting ko on karne ko KABHI mat bolo, aur unhe check karne ke liye koi tool mat chalao.");
                            }
                            c5911ly2 = new C5911ly1(new C7630sN2(strC0, false, z6), "refused");
                        }
                        c5911ly1 = c5911ly2;
                    }
                }
            } else {
                String str11 = c8434vN3.a;
                int iQ1 = q0(str11);
                String str12 = c8166uN2L.a;
                C1912Sj2 c1912Sj2 = new C1912Sj2(str12, iQ1, str11);
                String str13 = c8434vN3.c;
                int iQ2 = q0(str13);
                String str14 = c8434vN3.b;
                C1912Sj2 c1912Sj3 = new C1912Sj2(str14, iQ2, str13);
                String strOptString = jSONObject.optString("name");
                if (!H(str12, str14) || AbstractC8011tn2.o(strOptString) || iQ1 == iQ2) {
                    if (o) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z2) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if (z2) {
                        str2 = "family";
                    } else if (c8166uN2L.c()) {
                        str2 = c8166uN2L.b;
                    } else {
                        str2 = c8166uN2L.b;
                    }
                    iQ0 = q0(str2);
                    iE0 = e0(strW);
                    if (iQ0 >= iE0) {
                        C7630sN2 c7630sN3 = new C7630sN2(null, true, false);
                        if (z2) {
                            str6 = "face";
                        } else if (z3) {
                            str6 = "owner_turn";
                        } else if (z4) {
                            str6 = "owner_tail";
                        } else {
                            str6 = "trusted";
                        }
                        c5911ly1 = new C5911ly1(c7630sN3, str6);
                    } else {
                        int i8 = c8166uN2L.e;
                        String str15 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c8166uN2L.c)}, 1));
                        boolean z14 = o;
                        StringBuilder sbN3 = AbstractC0094Ax.n("GUARD block tool=", strW, " role=", str2, " conf=");
                        sbN3.append(AbstractC7055qD2.v(i8));
                        sbN3.append(" score=");
                        sbN3.append(str15);
                        sbN3.append(" armed=");
                        sbN3.append(z14);
                        sbN3.append(" need=");
                        sbN3.append(iE0);
                        sbN3.append(" have=");
                        sbN3.append(iQ0);
                        o0(sbN3.toString());
                        if (c8166uN2L.c()) {
                            if (o) {
                                Z = true;
                                zA0 = a0();
                                interfaceC0139Bi0 = Y;
                                if (interfaceC0139Bi0 != null) {
                                    interfaceC0139Bi0.k(Boolean.valueOf(zA0));
                                }
                            }
                            i2 = c8166uN2L.e;
                            String strF2 = f();
                            if (i2 == 5) {
                                strE2 = AbstractC6079mb1.e("[Voice Guardian] Awaaz-pehchan is phone pe chal nahi rahi, guard mode ON. '", strW, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan band hai — Settings.'");
                            } else {
                                strE2 = AbstractC6079mb1.e("[Voice Guardian] Awaaz-pehchan is phone pe chal nahi rahi, guard mode ON. '", strW, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan band hai — Settings.'");
                            }
                            c5911ly1 = new C5911ly1(new C7630sN2(strE2, false, false), "refused_unsure");
                        } else {
                            c8434vN2 = c8166uN2L.g;
                            if (c8434vN2 != null) {
                                if (c8166uN2L.b()) {
                                    Set set3 = AbstractC8277un0.a;
                                    str3 = c8434vN2.b;
                                    if (q0(c8434vN2.c) < q0(c8434vN2.a)) {
                                        str4 = str3;
                                    } else {
                                        str4 = null;
                                    }
                                    if (str4 == null) {
                                        str4 = c8166uN2L.a;
                                    }
                                    zH = H(c8166uN2L.a, c8434vN2.b);
                                    if (AbstractC8011tn2.o(str4)) {
                                        str4 = "doosri";
                                    }
                                    if (zH) {
                                        strE = AbstractC6079mb1.e("\"", str4, " ki awaaz hatao\" bolo, ya Voice Guardian me hata do.");
                                    } else {
                                        strE = "Voice Guardian me ek awaaz hata do.";
                                    }
                                    if (zH) {
                                        str5 = "";
                                    } else {
                                        str5 = " User haan kahe to maya_settings action=open key=voice_guardian se wo page khol sakti ho.";
                                    }
                                    StringBuilder sbN4 = AbstractC0094Ax.n("[Voice Guardian] Boss ki saved awaaz aur '", str4, "' ki saved awaaz ek jaisi hai, isliye pakka nahi ki boss hi bol rahe hain, aur '", str4, "' ke bharose pe '");
                                    AbstractC0707Gu0.p(sbN4, strW, "' nahi chalta. Tool MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Do saved awaazein ek jaisi hain. ", strE, "'");
                                    strC1 = NK.h(sbN4, str5, " Ye rok Voice Guardian ki hai, awaaz ki wajah se: Accessibility, app permissions ya phone ki kisi setting ko on karne ko KABHI mat bolo, aur unhe check karne ke liye koi tool mat chalao.");
                                } else {
                                    strC1 = c0(strW, c8166uN2L.a, str2);
                                }
                                c5911ly2 = new C5911ly1(new C7630sN2(strC1, false, false), "refused_tie");
                            } else {
                                if (e0(strW) >= 70) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (o) {
                                    iA = a(this);
                                } else {
                                    iA = C;
                                }
                                if (o) {
                                    z6 = false;
                                } else {
                                    z6 = false;
                                }
                                if (o) {
                                    strC0 = c0(strW, c8166uN2L.a, str2);
                                } else {
                                    strC0 = c0(strW, c8166uN2L.a, str2);
                                }
                                c5911ly2 = new C5911ly1(new C7630sN2(strC0, false, z6), "refused");
                            }
                            c5911ly1 = c5911ly2;
                        }
                    }
                } else {
                    if (iQ1 >= iQ2) {
                        c1912Sj2 = c1912Sj3;
                    }
                    if (AbstractC2894ag3.b(c1912Sj2.b, "boss")) {
                        if (o) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (z2) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (z2) {
                            str2 = "family";
                        } else if (c8166uN2L.c()) {
                            str2 = c8166uN2L.b;
                        } else {
                            str2 = c8166uN2L.b;
                        }
                        iQ0 = q0(str2);
                        iE0 = e0(strW);
                        if (iQ0 >= iE0) {
                            C7630sN2 c7630sN4 = new C7630sN2(null, true, false);
                            if (z2) {
                                str6 = "face";
                            } else if (z3) {
                                str6 = "owner_turn";
                            } else if (z4) {
                                str6 = "owner_tail";
                            } else {
                                str6 = "trusted";
                            }
                            c5911ly1 = new C5911ly1(c7630sN4, str6);
                        } else {
                            int i9 = c8166uN2L.e;
                            String str16 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c8166uN2L.c)}, 1));
                            boolean z15 = o;
                            StringBuilder sbN5 = AbstractC0094Ax.n("GUARD block tool=", strW, " role=", str2, " conf=");
                            sbN5.append(AbstractC7055qD2.v(i9));
                            sbN5.append(" score=");
                            sbN5.append(str16);
                            sbN5.append(" armed=");
                            sbN5.append(z15);
                            sbN5.append(" need=");
                            sbN5.append(iE0);
                            sbN5.append(" have=");
                            sbN5.append(iQ0);
                            o0(sbN5.toString());
                            if (c8166uN2L.c()) {
                                if (o) {
                                    Z = true;
                                    zA0 = a0();
                                    interfaceC0139Bi0 = Y;
                                    if (interfaceC0139Bi0 != null) {
                                        interfaceC0139Bi0.k(Boolean.valueOf(zA0));
                                    }
                                }
                                i2 = c8166uN2L.e;
                                String strF3 = f();
                                if (i2 == 5) {
                                    strE2 = AbstractC6079mb1.e("[Voice Guardian] Awaaz-pehchan is phone pe chal nahi rahi, guard mode ON. '", strW, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan band hai — Settings.'");
                                } else {
                                    strE2 = AbstractC6079mb1.e("[Voice Guardian] Awaaz-pehchan is phone pe chal nahi rahi, guard mode ON. '", strW, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan band hai — Settings.'");
                                }
                                c5911ly1 = new C5911ly1(new C7630sN2(strE2, false, false), "refused_unsure");
                            } else {
                                c8434vN2 = c8166uN2L.g;
                                if (c8434vN2 != null) {
                                    if (c8166uN2L.b()) {
                                        Set set4 = AbstractC8277un0.a;
                                        str3 = c8434vN2.b;
                                        if (q0(c8434vN2.c) < q0(c8434vN2.a)) {
                                            str4 = str3;
                                        } else {
                                            str4 = null;
                                        }
                                        if (str4 == null) {
                                            str4 = c8166uN2L.a;
                                        }
                                        zH = H(c8166uN2L.a, c8434vN2.b);
                                        if (AbstractC8011tn2.o(str4)) {
                                            str4 = "doosri";
                                        }
                                        if (zH) {
                                            strE = AbstractC6079mb1.e("\"", str4, " ki awaaz hatao\" bolo, ya Voice Guardian me hata do.");
                                        } else {
                                            strE = "Voice Guardian me ek awaaz hata do.";
                                        }
                                        if (zH) {
                                            str5 = "";
                                        } else {
                                            str5 = " User haan kahe to maya_settings action=open key=voice_guardian se wo page khol sakti ho.";
                                        }
                                        StringBuilder sbN6 = AbstractC0094Ax.n("[Voice Guardian] Boss ki saved awaaz aur '", str4, "' ki saved awaaz ek jaisi hai, isliye pakka nahi ki boss hi bol rahe hain, aur '", str4, "' ke bharose pe '");
                                        AbstractC0707Gu0.p(sbN6, strW, "' nahi chalta. Tool MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Do saved awaazein ek jaisi hain. ", strE, "'");
                                        strC1 = NK.h(sbN6, str5, " Ye rok Voice Guardian ki hai, awaaz ki wajah se: Accessibility, app permissions ya phone ki kisi setting ko on karne ko KABHI mat bolo, aur unhe check karne ke liye koi tool mat chalao.");
                                    } else {
                                        strC1 = c0(strW, c8166uN2L.a, str2);
                                    }
                                    c5911ly2 = new C5911ly1(new C7630sN2(strC1, false, false), "refused_tie");
                                } else {
                                    if (e0(strW) >= 70) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (o) {
                                        iA = a(this);
                                    } else {
                                        iA = C;
                                    }
                                    if (o) {
                                        z6 = false;
                                    } else {
                                        z6 = false;
                                    }
                                    if (o) {
                                        strC0 = c0(strW, c8166uN2L.a, str2);
                                    } else {
                                        strC0 = c0(strW, c8166uN2L.a, str2);
                                    }
                                    c5911ly2 = new C5911ly1(new C7630sN2(strC0, false, z6), "refused");
                                }
                                c5911ly1 = c5911ly2;
                            }
                        }
                    } else {
                        String str17 = c1912Sj2.a;
                        if (AbstractC8011tn2.n(AbstractC5868ln2.s0(str17).toString(), AbstractC5868ln2.s0(strOptString).toString()) && (!AbstractC8011tn2.o(str17))) {
                            c5911ly1 = new C5911ly1(new C7630sN2(null, true, false), "twin_cure");
                        } else {
                            if (o) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (z2) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (z2) {
                                str2 = "family";
                            } else if (c8166uN2L.c()) {
                                str2 = c8166uN2L.b;
                            } else {
                                str2 = c8166uN2L.b;
                            }
                            iQ0 = q0(str2);
                            iE0 = e0(strW);
                            if (iQ0 >= iE0) {
                                C7630sN2 c7630sN5 = new C7630sN2(null, true, false);
                                if (z2) {
                                    str6 = "face";
                                } else if (z3) {
                                    str6 = "owner_turn";
                                } else if (z4) {
                                    str6 = "owner_tail";
                                } else {
                                    str6 = "trusted";
                                }
                                c5911ly1 = new C5911ly1(c7630sN5, str6);
                            } else {
                                int i10 = c8166uN2L.e;
                                String str18 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c8166uN2L.c)}, 1));
                                boolean z16 = o;
                                StringBuilder sbN7 = AbstractC0094Ax.n("GUARD block tool=", strW, " role=", str2, " conf=");
                                sbN7.append(AbstractC7055qD2.v(i10));
                                sbN7.append(" score=");
                                sbN7.append(str18);
                                sbN7.append(" armed=");
                                sbN7.append(z16);
                                sbN7.append(" need=");
                                sbN7.append(iE0);
                                sbN7.append(" have=");
                                sbN7.append(iQ0);
                                o0(sbN7.toString());
                                if (c8166uN2L.c()) {
                                    if (o) {
                                        Z = true;
                                        zA0 = a0();
                                        interfaceC0139Bi0 = Y;
                                        if (interfaceC0139Bi0 != null) {
                                            interfaceC0139Bi0.k(Boolean.valueOf(zA0));
                                        }
                                    }
                                    i2 = c8166uN2L.e;
                                    String strF4 = f();
                                    if (i2 == 5) {
                                        strE2 = AbstractC6079mb1.e("[Voice Guardian] Awaaz-pehchan is phone pe chal nahi rahi, guard mode ON. '", strW, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan band hai — Settings.'");
                                    } else {
                                        strE2 = AbstractC6079mb1.e("[Voice Guardian] Awaaz-pehchan is phone pe chal nahi rahi, guard mode ON. '", strW, "' MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Pehchan band hai — Settings.'");
                                    }
                                    c5911ly1 = new C5911ly1(new C7630sN2(strE2, false, false), "refused_unsure");
                                } else {
                                    c8434vN2 = c8166uN2L.g;
                                    if (c8434vN2 != null) {
                                        if (c8166uN2L.b()) {
                                            Set set5 = AbstractC8277un0.a;
                                            str3 = c8434vN2.b;
                                            if (q0(c8434vN2.c) < q0(c8434vN2.a)) {
                                                str4 = str3;
                                            } else {
                                                str4 = null;
                                            }
                                            if (str4 == null) {
                                                str4 = c8166uN2L.a;
                                            }
                                            zH = H(c8166uN2L.a, c8434vN2.b);
                                            if (AbstractC8011tn2.o(str4)) {
                                                str4 = "doosri";
                                            }
                                            if (zH) {
                                                strE = AbstractC6079mb1.e("\"", str4, " ki awaaz hatao\" bolo, ya Voice Guardian me hata do.");
                                            } else {
                                                strE = "Voice Guardian me ek awaaz hata do.";
                                            }
                                            if (zH) {
                                                str5 = "";
                                            } else {
                                                str5 = " User haan kahe to maya_settings action=open key=voice_guardian se wo page khol sakti ho.";
                                            }
                                            StringBuilder sbN8 = AbstractC0094Ax.n("[Voice Guardian] Boss ki saved awaaz aur '", str4, "' ki saved awaaz ek jaisi hai, isliye pakka nahi ki boss hi bol rahe hain, aur '", str4, "' ke bharose pe '");
                                            AbstractC0707Gu0.p(sbN8, strW, "' nahi chalta. Tool MAT chalao. Sirf ye shabd bolo, EXACTLY, isse ek shabd zyada nahi — koi wajah, koi sorry, koi sawaal, koi Settings ki baat nahi: 'Do saved awaazein ek jaisi hain. ", strE, "'");
                                            strC1 = NK.h(sbN8, str5, " Ye rok Voice Guardian ki hai, awaaz ki wajah se: Accessibility, app permissions ya phone ki kisi setting ko on karne ko KABHI mat bolo, aur unhe check karne ke liye koi tool mat chalao.");
                                        } else {
                                            strC1 = c0(strW, c8166uN2L.a, str2);
                                        }
                                        c5911ly2 = new C5911ly1(new C7630sN2(strC1, false, false), "refused_tie");
                                    } else {
                                        if (e0(strW) >= 70) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (o) {
                                            iA = a(this);
                                        } else {
                                            iA = C;
                                        }
                                        if (o) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        if (o) {
                                            strC0 = c0(strW, c8166uN2L.a, str2);
                                        } else {
                                            strC0 = c0(strW, c8166uN2L.a, str2);
                                        }
                                        c5911ly2 = new C5911ly1(new C7630sN2(strC0, false, z6), "refused");
                                    }
                                    c5911ly1 = c5911ly2;
                                }
                            }
                        }
                    }
                }
            }
        }
        C7630sN2 c7630sN6 = (C7630sN2) c5911ly1.O;
        p0(strW, c7630sN6, (String) c5911ly1.P);
        return c7630sN6;
    }
}
