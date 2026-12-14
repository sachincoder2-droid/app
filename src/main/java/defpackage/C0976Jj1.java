package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Jj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0976Jj1 implements InterfaceC3035bC2 {
    public static final Map c = PU0.g(new C5911ly1("youtube_music", new C0040Aj1("YT Music", "com.google.android.apps.youtube.music", C1371Ne1.b0, C1371Ne1.c0)), new C5911ly1("spotify", new C0040Aj1("Spotify", "com.spotify.music", C1371Ne1.d0, C1371Ne1.e0)), new C5911ly1("gaana", new C0040Aj1("Gaana", "com.gaana", C1371Ne1.f0, C1371Ne1.g0)), new C5911ly1("youtube", new C0040Aj1("YouTube", "com.google.android.youtube", C1371Ne1.h0, C1371Ne1.i0)));
    public static final Map d = PU0.g(new C5911ly1("yt music", "youtube_music"), new C5911ly1("ytmusic", "youtube_music"), new C5911ly1("youtube music", "youtube_music"), new C5911ly1("yt", "youtube"));
    public final Context a;
    public final List b = AbstractC6820pM.i("play_song", "play_favorite_song", "set_music_preferences");

    public C0976Jj1(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1877540032) {
            if (iHashCode != -1786955763) {
                if (iHashCode == 782249281 && str.equals("set_music_preferences")) {
                    return i(jSONObject.optString("default_app"), jSONObject.optString("favorite_song"), interfaceC4174fU);
                }
            } else if (str.equals("play_favorite_song")) {
                return f(interfaceC4174fU);
            }
        } else if (str.equals("play_song")) {
            return h(jSONObject.getString("query"), interfaceC4174fU);
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("play_song"), C7854tC2.a("play_favorite_song"), C7854tC2.a("set_music_preferences"));
    }

    public final S72 d() {
        return S72.g.d(this.a);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0126  */
    /* JADX WARN: Code duplicated, block: B:53:0x0134  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0161  */
    /* JADX WARN: Code duplicated, block: B:67:0x0186  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d1 A[Catch: Exception -> 0x01f1, TryCatch #6 {Exception -> 0x01f1, blocks: (B:77:0x01c9, B:79:0x01d1, B:84:0x01f7, B:87:0x0201, B:89:0x0230, B:88:0x0219), top: B:123:0x01c9 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0201 A[Catch: Exception -> 0x01f1, TRY_ENTER, TryCatch #6 {Exception -> 0x01f1, blocks: (B:77:0x01c9, B:79:0x01d1, B:84:0x01f7, B:87:0x0201, B:89:0x0230, B:88:0x0219), top: B:123:0x01c9 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0219 A[Catch: Exception -> 0x01f1, TryCatch #6 {Exception -> 0x01f1, blocks: (B:77:0x01c9, B:79:0x01d1, B:84:0x01f7, B:87:0x0201, B:89:0x0230, B:88:0x0219), top: B:123:0x01c9 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0244  */
    /* JADX WARN: Code duplicated, block: B:98:0x0299  */
    /* JADX WARN: Code duplicated, block: B:99:0x029a A[Catch: Exception -> 0x029e, TRY_LEAVE, TryCatch #0 {Exception -> 0x029e, blocks: (B:96:0x024e, B:99:0x029a), top: B:111:0x024e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x01d1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x0201, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x0219, please report this as an issue */
    public final Object e(String str, String str2, boolean z, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0144Bj1 c0144Bj1;
        C0976Jj1 c0976Jj1;
        C0040Aj1 c0040Aj1;
        String str3;
        C0040Aj1 c0040Aj2;
        JSONObject jSONObjectR;
        String str4;
        String str5;
        String str6;
        C0976Jj1 c0976Jj2;
        MX2 mx2;
        JSONObject jSONObject;
        boolean zB;
        String str7;
        String str8;
        JSONObject jSONObject2;
        String str9 = str;
        String str10 = str2;
        String str11 = "YouTube pe '";
        if (interfaceC4174fU instanceof C0144Bj1) {
            c0144Bj1 = (C0144Bj1) interfaceC4174fU;
            int i = c0144Bj1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0144Bj1.W = i - Integer.MIN_VALUE;
            } else {
                c0144Bj1 = new C0144Bj1(this, interfaceC4174fU);
            }
        } else {
            c0144Bj1 = new C0144Bj1(this, interfaceC4174fU);
        }
        Object objF = c0144Bj1.U;
        XU xu = XU.O;
        int i2 = c0144Bj1.W;
        String str12 = "error";
        String str13 = "android.intent.action.VIEW";
        try {
            if (i2 == 0) {
                Gg3.i(objF);
                if (z) {
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    C0248Cj1 c0248Cj1 = new C0248Cj1(this, str10, str9, null);
                    c0144Bj1.R = this;
                    c0144Bj1.S = str9;
                    c0144Bj1.T = str10;
                    c0144Bj1.W = 1;
                    if (AbstractC5030if3.h(executorC8203uX, c0248Cj1, c0144Bj1) == xu) {
                        return xu;
                    }
                }
                c0976Jj1 = this;
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        c0040Aj2 = (C0040Aj1) c0144Bj1.T;
                        str10 = c0144Bj1.S;
                        str3 = (String) c0144Bj1.R;
                        Gg3.i(objF);
                        if (((Boolean) objF).booleanValue()) {
                            return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(c0040Aj2.a, " pe '", str10, "' chalu kar diya 🎶"), true);
                        }
                        File file = AbstractC3806e6.a;
                        PU1.f("MUSIC play-from-search unconfirmed app=", str3);
                        String str14 = c0040Aj2.a;
                        StringBuilder sbC = AbstractC2868ab2.c(str14, " ko '", str10, "' chalane ko bol diya, par awaaz shuru hoti abhi tak nahi dikhi — 'chal raha hai' mat bolna. User se poochho baj raha hai ya nahi; nahi to ", str14);
                        sbC.append(" me khud play daba dein.");
                        jSONObjectR = AbstractC0094Ax.r("success", "message", sbC.toString(), true);
                        if (!AbstractC8011tn2.o("unverified")) {
                            jSONObjectR.put("_reason", "unverified");
                        }
                        return jSONObjectR;
                    }
                    if (i2 == 3) {
                        c0040Aj1 = (C0040Aj1) c0144Bj1.T;
                        str10 = c0144Bj1.S;
                        c0976Jj1 = (C0976Jj1) c0144Bj1.R;
                        Gg3.i(objF);
                        str11 = "YouTube pe '";
                        str12 = "error";
                        str13 = "android.intent.action.VIEW";
                        mx2 = (MX2) objF;
                        if (mx2 != null) {
                            return Tg3.f(str10, mx2);
                        }
                        str4 = str13;
                        Intent intent = new Intent(str4, Uri.parse((String) c0040Aj1.c.k(str10)));
                        str5 = c0040Aj1.b;
                        c0976Jj1.a.startActivity(intent.setPackage(str5).addFlags(268435456));
                        if (AbstractC2894ag3.b(str5, "com.google.android.youtube")) {
                            try {
                                C0675Gm0 c0675Gm0 = C0675Gm0.Y;
                                c0144Bj1.R = c0976Jj1;
                                c0144Bj1.S = str10;
                                c0144Bj1.T = c0040Aj1;
                                c0144Bj1.W = 4;
                                objF = c0675Gm0.Z(c0144Bj1);
                                if (objF == xu) {
                                    return xu;
                                }
                                c0976Jj2 = c0976Jj1;
                                if (((Boolean) objF).booleanValue()) {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("success", true);
                                    jSONObject3.put("message", str11 + str10 + "' ka pehla video chala diya 🎶");
                                    return jSONObject3;
                                }
                            } catch (Exception unused) {
                                c0976Jj2 = c0976Jj1;
                                str6 = str12;
                                c0976Jj2.a.startActivity(new Intent(str4, Uri.parse((String) c0040Aj1.d.k(str10))).addFlags(268435456));
                                String str15 = c0040Aj1.a + " app is phone pe nahi mila, isliye browser me '" + str10 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
                                jSONObject = new JSONObject();
                                jSONObject.put("success", false);
                                jSONObject.put("message", str15);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObject;
                                }
                                jSONObject.put("_reason", "not_found");
                                return jSONObject;
                            }
                        } else {
                            c0976Jj2 = c0976Jj1;
                        }
                        zB = AbstractC2894ag3.b(c0040Aj1.b, "com.google.android.youtube");
                        str7 = c0040Aj1.a;
                        if (zB) {
                            str8 = str7 + " pe '" + str10 + "' search khol diya — pehla video khud tap nahi kar payi (accessibility service ON hai to next time chala dungi), tap karke chala lo.";
                        } else {
                            str8 = str7 + " pe '" + str10 + "' khol diya 🎶 — gaana tap karke chala lo.";
                        }
                        jSONObject2 = new JSONObject();
                        jSONObject2.put("success", false);
                        jSONObject2.put("message", str8);
                        if (AbstractC8011tn2.o(str12)) {
                            return jSONObject2;
                        }
                        str6 = str12;
                        jSONObject2.put("_reason", str6);
                        return jSONObject2;
                    }
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0040Aj1 = (C0040Aj1) c0144Bj1.T;
                    str10 = c0144Bj1.S;
                    c0976Jj2 = (C0976Jj1) c0144Bj1.R;
                    try {
                        Gg3.i(objF);
                        str11 = "YouTube pe '";
                        str12 = "error";
                        str4 = "android.intent.action.VIEW";
                        try {
                            if (((Boolean) objF).booleanValue()) {
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("success", true);
                                jSONObject4.put("message", str11 + str10 + "' ka pehla video chala diya 🎶");
                                return jSONObject4;
                            }
                            zB = AbstractC2894ag3.b(c0040Aj1.b, "com.google.android.youtube");
                            str7 = c0040Aj1.a;
                            if (zB) {
                                str8 = str7 + " pe '" + str10 + "' search khol diya — pehla video khud tap nahi kar payi (accessibility service ON hai to next time chala dungi), tap karke chala lo.";
                            } else {
                                str8 = str7 + " pe '" + str10 + "' khol diya 🎶 — gaana tap karke chala lo.";
                            }
                            jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", str8);
                            if (AbstractC8011tn2.o(str12)) {
                                return jSONObject2;
                            }
                            str6 = str12;
                            try {
                                jSONObject2.put("_reason", str6);
                                return jSONObject2;
                            } catch (Exception unused2) {
                                try {
                                    c0976Jj2.a.startActivity(new Intent(str4, Uri.parse((String) c0040Aj1.d.k(str10))).addFlags(268435456));
                                    String str16 = c0040Aj1.a + " app is phone pe nahi mila, isliye browser me '" + str10 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
                                    jSONObject = new JSONObject();
                                    jSONObject.put("success", false);
                                    jSONObject.put("message", str16);
                                    if (AbstractC8011tn2.o("not_found")) {
                                        return jSONObject;
                                    }
                                    jSONObject.put("_reason", "not_found");
                                    return jSONObject;
                                } catch (Exception e) {
                                    JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Music khol nahi paya (", e.getClass().getSimpleName(), ") — gaana chala NAHI."), false);
                                    if (!AbstractC8011tn2.o(str6)) {
                                        jSONObjectR2.put("_reason", str6);
                                    }
                                    return jSONObjectR2;
                                }
                            }
                        } catch (Exception unused3) {
                            str6 = str12;
                            c0976Jj2.a.startActivity(new Intent(str4, Uri.parse((String) c0040Aj1.d.k(str10))).addFlags(268435456));
                            String str17 = c0040Aj1.a + " app is phone pe nahi mila, isliye browser me '" + str10 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
                            jSONObject = new JSONObject();
                            jSONObject.put("success", false);
                            jSONObject.put("message", str17);
                            if (AbstractC8011tn2.o("not_found")) {
                                return jSONObject;
                            }
                            jSONObject.put("_reason", "not_found");
                            return jSONObject;
                        }
                    } catch (Exception unused4) {
                        str6 = "error";
                        str4 = "android.intent.action.VIEW";
                        c0976Jj2.a.startActivity(new Intent(str4, Uri.parse((String) c0040Aj1.d.k(str10))).addFlags(268435456));
                        String str18 = c0040Aj1.a + " app is phone pe nahi mila, isliye browser me '" + str10 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
                        jSONObject = new JSONObject();
                        jSONObject.put("success", false);
                        jSONObject.put("message", str18);
                        if (AbstractC8011tn2.o("not_found")) {
                            return jSONObject;
                        }
                        jSONObject.put("_reason", "not_found");
                        return jSONObject;
                    }
                }
                String str19 = (String) c0144Bj1.T;
                String str20 = c0144Bj1.S;
                c0976Jj1 = (C0976Jj1) c0144Bj1.R;
                Gg3.i(objF);
                str10 = str19;
                str9 = str20;
            }
            c0976Jj1.a.startActivity(intent.setPackage(str5).addFlags(268435456));
            if (AbstractC2894ag3.b(str5, "com.google.android.youtube")) {
                C0675Gm0 c0675Gm1 = C0675Gm0.Y;
                c0144Bj1.R = c0976Jj1;
                c0144Bj1.S = str10;
                c0144Bj1.T = c0040Aj1;
                c0144Bj1.W = 4;
                objF = c0675Gm1.Z(c0144Bj1);
                if (objF == xu) {
                    return xu;
                }
                c0976Jj2 = c0976Jj1;
                if (((Boolean) objF).booleanValue()) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("success", true);
                    jSONObject5.put("message", str11 + str10 + "' ka pehla video chala diya 🎶");
                    return jSONObject5;
                }
            } else {
                c0976Jj2 = c0976Jj1;
            }
            zB = AbstractC2894ag3.b(c0040Aj1.b, "com.google.android.youtube");
            str7 = c0040Aj1.a;
            if (zB) {
                str8 = str7 + " pe '" + str10 + "' search khol diya — pehla video khud tap nahi kar payi (accessibility service ON hai to next time chala dungi), tap karke chala lo.";
            } else {
                str8 = str7 + " pe '" + str10 + "' khol diya 🎶 — gaana tap karke chala lo.";
            }
            jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("message", str8);
            if (AbstractC8011tn2.o(str12)) {
                return jSONObject2;
            }
            str6 = str12;
            jSONObject2.put("_reason", str6);
            return jSONObject2;
        } catch (Exception unused5) {
            str6 = str12;
            c0976Jj2 = c0976Jj1;
            c0976Jj2.a.startActivity(new Intent(str4, Uri.parse((String) c0040Aj1.d.k(str10))).addFlags(268435456));
            String str110 = c0040Aj1.a + " app is phone pe nahi mila, isliye browser me '" + str10 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
            jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("message", str110);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObject;
            }
            jSONObject.put("_reason", "not_found");
            return jSONObject;
        }
        Map map = c;
        C0040Aj1 c0040Aj3 = (C0040Aj1) map.get(str9);
        if (c0040Aj3 == null) {
            c0040Aj3 = (C0040Aj1) map.get("youtube");
        }
        String str21 = c0040Aj3.b;
        if (!AbstractC2894ag3.b(str21, "com.google.android.youtube")) {
            Context context = c0976Jj1.a;
            if (!AbstractC8011tn2.o(str10)) {
                Intent intent2 = new Intent("android.media.action.MEDIA_PLAY_FROM_SEARCH");
                intent2.putExtra("query", str10);
                intent2.putExtra("android.intent.extra.focus", "vnd.android.cursor.item/*");
                if (str21 != null) {
                    intent2.setPackage(str21);
                }
                intent2.addFlags(268435456);
                try {
                    context.startActivity(intent2);
                    XX2 xx2 = XX2.a;
                    c0144Bj1.R = str9;
                    c0144Bj1.S = str10;
                    c0144Bj1.T = c0040Aj3;
                    c0144Bj1.W = 2;
                    objF = xx2.b(c0976Jj1.a, 8000L, c0144Bj1);
                    if (objF == xu) {
                        return xu;
                    }
                    str3 = str9;
                    c0040Aj2 = c0040Aj3;
                    if (((Boolean) objF).booleanValue()) {
                        return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(c0040Aj2.a, " pe '", str10, "' chalu kar diya 🎶"), true);
                    }
                    File file2 = AbstractC3806e6.a;
                    PU1.f("MUSIC play-from-search unconfirmed app=", str3);
                    String str111 = c0040Aj2.a;
                    StringBuilder sbC2 = AbstractC2868ab2.c(str111, " ko '", str10, "' chalane ko bol diya, par awaaz shuru hoti abhi tak nahi dikhi — 'chal raha hai' mat bolna. User se poochho baj raha hai ya nahi; nahi to ", str111);
                    sbC2.append(" me khud play daba dein.");
                    jSONObjectR = AbstractC0094Ax.r("success", "message", sbC2.toString(), true);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR.put("_reason", "unverified");
                    }
                    return jSONObjectR;
                } catch (Exception unused6) {
                }
            }
        }
        if (AbstractC2894ag3.b(str21, "com.google.android.youtube")) {
            XX2 xx3 = XX2.a;
            Context context2 = c0976Jj1.a;
            c0144Bj1.R = c0976Jj1;
            c0144Bj1.S = str10;
            c0144Bj1.T = c0040Aj3;
            c0144Bj1.W = 3;
            objF = xx3.f(c0144Bj1, context2, str10);
            if (objF == xu) {
                return xu;
            }
            c0040Aj1 = c0040Aj3;
            mx2 = (MX2) objF;
            if (mx2 != null) {
                return Tg3.f(str10, mx2);
            }
        } else {
            c0040Aj1 = c0040Aj3;
        }
        str4 = str13;
        Intent intent3 = new Intent(str4, Uri.parse((String) c0040Aj1.c.k(str10)));
        str5 = c0040Aj1.b;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:109:0x021c  */
    /* JADX WARN: Code duplicated, block: B:110:0x021f  */
    /* JADX WARN: Code duplicated, block: B:113:0x024e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0282  */
    /* JADX WARN: Code duplicated, block: B:142:0x0307  */
    /* JADX WARN: Code duplicated, block: B:145:0x032c  */
    /* JADX WARN: Code duplicated, block: B:151:0x034a  */
    /* JADX WARN: Code duplicated, block: B:153:0x035b  */
    /* JADX WARN: Code duplicated, block: B:162:0x037a  */
    /* JADX WARN: Code duplicated, block: B:175:0x03b6 A[EDGE_INSN: B:175:0x03b6->B:190:0x03f8 BREAK  A[LOOP:8: B:184:0x03d0->B:189:0x03f5]] */
    /* JADX WARN: Code duplicated, block: B:191:0x0400  */
    /* JADX WARN: Code duplicated, block: B:193:0x0403  */
    /* JADX WARN: Code duplicated, block: B:198:0x0421  */
    /* JADX WARN: Code duplicated, block: B:204:0x043f  */
    /* JADX WARN: Code duplicated, block: B:207:0x044a  */
    /* JADX WARN: Code duplicated, block: B:208:0x044c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0457  */
    /* JADX WARN: Code duplicated, block: B:214:0x0471  */
    /* JADX WARN: Code duplicated, block: B:219:0x047d  */
    /* JADX WARN: Code duplicated, block: B:220:0x048e  */
    /* JADX WARN: Code duplicated, block: B:234:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:236:0x04db  */
    /* JADX WARN: Code duplicated, block: B:244:0x0517 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:250:0x0525  */
    /* JADX WARN: Code duplicated, block: B:252:0x052b  */
    /* JADX WARN: Code duplicated, block: B:256:0x053a  */
    /* JADX WARN: Code duplicated, block: B:259:0x0549  */
    /* JADX WARN: Code duplicated, block: B:261:0x0551  */
    /* JADX WARN: Code duplicated, block: B:262:0x055f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x0561  */
    /* JADX WARN: Code duplicated, block: B:264:0x056a  */
    /* JADX WARN: Code duplicated, block: B:267:0x0570  */
    /* JADX WARN: Code duplicated, block: B:270:0x057a  */
    /* JADX WARN: Code duplicated, block: B:273:0x058b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:274:0x058c A[PHI: r1
  0x058c: PHI (r1v28 java.lang.Object) = (r1v24 java.lang.Object), (r1v1 java.lang.Object) binds: [B:272:0x0589, B:18:0x0046] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:275:0x058d  */
    /* JADX WARN: Code duplicated, block: B:277:0x0597  */
    /* JADX WARN: Code duplicated, block: B:278:0x0599  */
    /* JADX WARN: Code duplicated, block: B:282:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:285:0x05d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:286:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:289:0x05df  */
    /* JADX WARN: Code duplicated, block: B:290:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:302:0x012b A[EDGE_INSN: B:302:0x012b->B:61:0x012b BREAK  A[LOOP:0: B:34:0x00ba->B:59:0x0120], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x0120 A[EDGE_INSN: B:306:0x0120->B:59:0x0120 BREAK  A[LOOP:1: B:42:0x00e2->B:60:0x0128], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:? A[LOOP:2: B:52:0x0104->B:311:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0406 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x01a3 A[EDGE_INSN: B:318:0x01a3->B:85:0x01a3 BREAK  A[LOOP:5: B:78:0x0184->B:83:0x019d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x033b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x0326 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x0375 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x036b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0261 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x0434 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x041b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x04b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x04ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:54:0x010a  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0128 A[LOOP:1: B:42:0x00e2->B:60:0x0128, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0153  */
    /* JADX WARN: Code duplicated, block: B:73:0x016a  */
    /* JADX WARN: Code duplicated, block: B:74:0x016f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0174  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0188  */
    /* JADX WARN: Code duplicated, block: B:83:0x019d A[LOOP:5: B:78:0x0184->B:83:0x019d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:90:0x01af  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ce  */
    public final Object f(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0352Dj1 c0352Dj1;
        C0976Jj1 c0976Jj1;
        C0976Jj1 c0976Jj2;
        C4205fb1 c4205fb1;
        long jLongValue;
        List list;
        String str;
        ArrayList arrayList;
        Iterator it;
        boolean zHasNext;
        List list2;
        ArrayList arrayList2;
        Iterator it2;
        XU xu;
        C4205fb1 c4205fb2;
        ArrayList arrayList3;
        Iterator it3;
        Object next;
        long j;
        Object next2;
        long j2;
        C7866tF2 c7866tF2;
        C6083mc0 c6083mc0;
        C4205fb1 c4205fb3;
        boolean z;
        String lowerCase;
        Iterator it4;
        C5547kc0 c5547kc0;
        C5547kc0 c5547kc1;
        String str2;
        YB0 it5;
        Object next3;
        Integer num;
        int iIntValue;
        Iterator it6;
        String lowerCase2;
        Iterator it7;
        int length;
        int i;
        XU xu2;
        C4205fb1 c4205fb4;
        String strX0;
        String string;
        int length2;
        int iL;
        C7866tF2 c7866tF3;
        ArrayList arrayList4;
        Iterator it8;
        int i2;
        int i3;
        boolean z2;
        int i4;
        int i5;
        String str3;
        Iterator it9;
        int i6;
        YB0 it10;
        Object next4;
        Integer num2;
        int iIntValue2;
        int length3;
        Object next5;
        String str4;
        String lowerCase3;
        List list3;
        Iterator it11;
        Iterator it12;
        C5279jc0 c5279jc0;
        boolean z3;
        String str5;
        int i7;
        C5279jc0 c5279jc1;
        String str6;
        if (interfaceC4174fU instanceof C0352Dj1) {
            c0352Dj1 = (C0352Dj1) interfaceC4174fU;
            int i8 = c0352Dj1.X;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c0352Dj1.X = i8 - Integer.MIN_VALUE;
            } else {
                c0352Dj1 = new C0352Dj1(this, interfaceC4174fU);
            }
        } else {
            c0352Dj1 = new C0352Dj1(this, interfaceC4174fU);
        }
        Object objD = c0352Dj1.V;
        XU xu3 = XU.O;
        int i9 = c0352Dj1.X;
        if (i9 == 0) {
            Gg3.i(objD);
            S72 s72D = d();
            c0352Dj1.R = this;
            c0352Dj1.X = 1;
            objD = AbstractC7301r83.d(s72D.f, c0352Dj1);
            if (objD == xu3) {
                return xu3;
            }
            c0976Jj1 = this;
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 == 4) {
                            Gg3.i(objD);
                            return objD;
                        }
                        if (i9 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c5279jc1 = (C5279jc0) c0352Dj1.R;
                        Gg3.i(objD);
                        i7 = 1;
                        JSONObject jSONObject = (JSONObject) objD;
                        if (c5279jc1.b == i7) {
                            str6 = "Settings me save kiya hua";
                        } else {
                            str6 = "jo user ne bataya tha";
                        }
                        return new JSONObject(jSONObject.toString()).put("message", jSONObject.optString("message") + " [Favourite gaana (" + str6 + "): \"" + c5279jc1.a + "\". User ko yahi naam batao. Agar wo bole ye galat hai, sahi naam set_music_preferences(favorite_song=…) se save karo.]");
                    }
                    jLongValue = c0352Dj1.U;
                    c6083mc0 = c0352Dj1.T;
                    c4205fb3 = c0352Dj1.S;
                    c0976Jj2 = (C0976Jj1) c0352Dj1.R;
                    try {
                        Gg3.i(objD);
                        z = false;
                        try {
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        z = false;
                    }
                    str = "";
                    List list4 = AbstractC6619oc0.a;
                    if (c6083mc0 == null && c6083mc0.b > jLongValue) {
                        c5279jc0 = new C5279jc0(c6083mc0.a, 2);
                    } else if (!AbstractC8011tn2.o(str)) {
                        c5279jc0 = new C5279jc0(AbstractC5868ln2.s0(str).toString(), 1);
                    } else if (c6083mc0 != null) {
                        c5279jc0 = new C5279jc0(c6083mc0.a, 2);
                    } else {
                        c5279jc0 = null;
                    }
                    if (c5279jc0 == null) {
                        String str7 = c4205fb3.I;
                        str5 = AbstractC8011tn2.o(str7) ? "youtube" : str7;
                        c0352Dj1.R = null;
                        c0352Dj1.S = null;
                        c0352Dj1.T = null;
                        c0352Dj1.X = 4;
                        objD = c0976Jj2.g(str5, c0352Dj1);
                        if (objD == xu3) {
                            return xu3;
                        }
                        return objD;
                    }
                    File file = AbstractC3806e6.a;
                    boolean z4 = !AbstractC8011tn2.o(str);
                    if (c6083mc0 != null) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    StringBuilder sb = new StringBuilder("MUSIC favourite from=");
                    sb.append(NK.o(c5279jc0.b));
                    sb.append(" saved=");
                    sb.append(z4);
                    sb.append(" memory=");
                    AbstractC8442vP2.j(sb, z3);
                    String str8 = c4205fb3.I;
                    str5 = AbstractC8011tn2.o(str8) ? "youtube" : str8;
                    c0352Dj1.R = c5279jc0;
                    c0352Dj1.S = null;
                    c0352Dj1.T = null;
                    c0352Dj1.X = 5;
                    i7 = 1;
                    objD = c0976Jj2.e(str5, c5279jc0.a, true, c0352Dj1);
                    if (objD == xu3) {
                        return xu3;
                    }
                    c5279jc1 = c5279jc0;
                    JSONObject jSONObject2 = (JSONObject) objD;
                    if (c5279jc1.b == i7) {
                        str6 = "Settings me save kiya hua";
                    } else {
                        str6 = "jo user ne bataya tha";
                    }
                    return new JSONObject(jSONObject2.toString()).put("message", jSONObject2.optString("message") + " [Favourite gaana (" + str6 + "): \"" + c5279jc1.a + "\". User ko yahi naam batao. Agar wo bole ye galat hai, sahi naam set_music_preferences(favorite_song=…) se save karo.]");
                }
                c4205fb1 = c0352Dj1.S;
                C0976Jj1 c0976Jj3 = (C0976Jj1) c0352Dj1.R;
                Gg3.i(objD);
                c0976Jj2 = c0976Jj3;
                C5911ly1 c5911ly1 = (C5911ly1) objD;
                jLongValue = ((Number) c5911ly1.O).longValue();
                list = (List) c5911ly1.P;
                str = c4205fb1.J;
                List list5 = AbstractC6619oc0.a;
                arrayList = new ArrayList();
                it = list.iterator();
                while (true) {
                    zHasNext = it.hasNext();
                    list2 = AbstractC6619oc0.b;
                    if (zHasNext) {
                        break;
                    }
                    next5 = it.next();
                    str4 = ((C5547kc0) next5).a;
                    lowerCase3 = str4.toLowerCase(Locale.ROOT);
                    list3 = AbstractC6619oc0.a;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        it11 = list3.iterator();
                        while (it11.hasNext()) {
                            if (AbstractC5868ln2.x(lowerCase3, (String) it11.next(), false)) {
                                if (!(list2 instanceof Collection) && list2.isEmpty()) {
                                    break;
                                }
                                it12 = list2.iterator();
                                while (it12.hasNext()) {
                                    if (AbstractC5868ln2.x(lowerCase3, (String) it12.next(), false)) {
                                        if (!AbstractC6619oc0.a(str4)) {
                                            arrayList.add(next5);
                                            break;
                                        }
                                        break;
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
                arrayList2 = new ArrayList();
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    c5547kc1 = (C5547kc0) it2.next();
                    str2 = c5547kc1.a;
                    it5 = AbstractC9316yf3.o(0, str2.length()).iterator();
                    do {
                        if (it5.Q) {
                            next3 = null;
                            break;
                        }
                        next3 = it5.next();
                    } while (!AbstractC6619oc0.b(((Number) next3).intValue(), str2));
                    num = (Integer) next3;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    if (iIntValue >= 0) {
                        i6 = iIntValue + 1;
                        it10 = AbstractC9316yf3.o(i6, str2.length()).iterator();
                        while (true) {
                            if (it10.Q) {
                                it6 = it2;
                                next4 = null;
                                break;
                            }
                            next4 = it10.next();
                            it6 = it2;
                            if (AbstractC6619oc0.b(((Number) next4).intValue(), str2)) {
                                break;
                            }
                            it2 = it6;
                        }
                        num2 = (Integer) next4;
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = -1;
                        }
                        if (iIntValue2 > i6) {
                            string = AbstractC5868ln2.s0(str2.substring(i6, iIntValue2)).toString();
                            length3 = string.length();
                            if (2 <= length3 || length3 >= 81) {
                                string = null;
                            }
                            xu2 = xu3;
                            c4205fb4 = c4205fb1;
                        }
                        if (string != null) {
                            List listD0 = AbstractC5868ln2.d0(c5547kc1.a.toLowerCase(Locale.ROOT), new char[]{' ', ',', '.', ':'}, 0, 6);
                            arrayList4 = new ArrayList();
                            for (Object obj : listD0) {
                                if (!AbstractC8011tn2.o((String) obj)) {
                                    arrayList4.add(obj);
                                }
                            }
                            it8 = arrayList4.iterator();
                            i2 = 0;
                            while (true) {
                                if (it8.hasNext()) {
                                    i3 = -1;
                                    break;
                                }
                                str3 = (String) it8.next();
                                it9 = it8;
                                if (!AbstractC8011tn2.u(str3, "favourite", false) || AbstractC8011tn2.u(str3, "favorite", false) || AbstractC8011tn2.u(str3, "pasandida", false)) {
                                    i3 = i2;
                                    break;
                                }
                                i2++;
                                it8 = it9;
                            }
                            if (i3 >= 0 && (i4 = i3 + 1) < arrayList4.size()) {
                                String str9 = (String) arrayList4.get(i4);
                                boolean z5 = list2 instanceof Collection;
                                if (!z5 || !list2.isEmpty()) {
                                    Iterator it13 = list2.iterator();
                                    while (true) {
                                        if (it13.hasNext()) {
                                            Iterator it14 = it13;
                                            if (!AbstractC8011tn2.u(str9, AbstractC5868ln2.s0((String) it13.next()).toString(), false)) {
                                                it13 = it14;
                                            }
                                        } else {
                                            i5 = i3 + 2;
                                            if (i5 < arrayList4.size() && (!z5 || !list2.isEmpty())) {
                                                Iterator it15 = list2.iterator();
                                                while (true) {
                                                    if (it15.hasNext()) {
                                                        Iterator it16 = it15;
                                                        if (AbstractC8011tn2.u((String) arrayList4.get(i5), AbstractC5868ln2.s0((String) it15.next()).toString(), false)) {
                                                            z2 = true;
                                                            break;
                                                        }
                                                        it15 = it16;
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        break;
                                    }
                                }
                                i5 = i3 + 2;
                                if (i5 < arrayList4.size()) {
                                    z2 = false;
                                    break;
                                }
                                z2 = false;
                                break;
                            }
                            z2 = false;
                            break;
                            c7866tF3 = new C7866tF2(c5547kc1, string, Boolean.valueOf(z2));
                        } else {
                            c7866tF3 = null;
                        }
                        if (c7866tF3 != null) {
                            arrayList2.add(c7866tF3);
                        }
                        it2 = it6;
                        xu3 = xu2;
                        c4205fb1 = c4205fb4;
                    } else {
                        it6 = it2;
                    }
                    lowerCase2 = str2.toLowerCase(Locale.ROOT);
                    it7 = list2.iterator();
                    length = 0;
                    i = -1;
                    while (it7.hasNext()) {
                        String str10 = (String) it7.next();
                        Iterator it17 = it7;
                        XU xu4 = xu3;
                        C4205fb1 c4205fb5 = c4205fb1;
                        iL = AbstractC5868ln2.L(lowerCase2, AbstractC5868ln2.s0(str10).toString(), 0, false, 6);
                        if (iL < 0 && (i < 0 || iL < i)) {
                            length = AbstractC5868ln2.s0(str10).toString().length();
                            i = iL;
                        }
                        xu3 = xu4;
                        it7 = it17;
                        c4205fb1 = c4205fb5;
                    }
                    xu2 = xu3;
                    c4205fb4 = c4205fb1;
                    if (i >= 0) {
                        string = null;
                        break;
                    }
                    strX0 = AbstractC5868ln2.x0(AbstractC5868ln2.s0(str2.substring(i + length)).toString(), ':', '-', ' ');
                    for (String str11 : AbstractC6820pM.i("ab ", "is ", "hai ")) {
                        if (AbstractC8011tn2.u(strX0.toLowerCase(Locale.ROOT), str11, false)) {
                            strX0 = strX0.substring(str11.length());
                        }
                    }
                    for (String str12 : AbstractC6820pM.i(" hai.", " hai", ".")) {
                        if (AbstractC8011tn2.l(strX0.toLowerCase(Locale.ROOT), str12, false)) {
                            strX0 = AbstractC5868ln2.B(str12.length(), strX0);
                        }
                    }
                    string = AbstractC5868ln2.s0(strX0).toString();
                    length2 = string.length();
                    if (2 > length2 || length2 >= 81) {
                        string = null;
                        break;
                    }
                    List listD1 = AbstractC5868ln2.d0(string.toLowerCase(Locale.ROOT), new char[]{' '}, 0, 6);
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj2 : listD1) {
                        if (!AbstractC8011tn2.o((String) obj2)) {
                            arrayList5.add(obj2);
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        Iterator it18 = arrayList5.iterator();
                        while (it18.hasNext()) {
                            if (AbstractC6619oc0.c.contains((String) it18.next())) {
                                string = null;
                                break;
                            }
                        }
                    }
                    if (string != null) {
                        List listD2 = AbstractC5868ln2.d0(c5547kc1.a.toLowerCase(Locale.ROOT), new char[]{' ', ',', '.', ':'}, 0, 6);
                        arrayList4 = new ArrayList();
                        while (r5.hasNext()) {
                            if (!AbstractC8011tn2.o((String) obj)) {
                                arrayList4.add(obj);
                            }
                        }
                        it8 = arrayList4.iterator();
                        i2 = 0;
                        while (true) {
                            if (it8.hasNext()) {
                                i3 = -1;
                                break;
                            }
                            str3 = (String) it8.next();
                            it9 = it8;
                            if (AbstractC8011tn2.u(str3, "favourite", false)) {
                            }
                            i3 = i2;
                            break;
                            if (i3 >= 0) {
                                z2 = false;
                                break;
                            }
                            z2 = false;
                            break;
                            c7866tF3 = new C7866tF2(c5547kc1, string, Boolean.valueOf(z2));
                            i2++;
                            it8 = it9;
                        }
                    } else {
                        c7866tF3 = null;
                    }
                    if (c7866tF3 != null) {
                        arrayList2.add(c7866tF3);
                    }
                    it2 = it6;
                    xu3 = xu2;
                    c4205fb1 = c4205fb4;
                }
                xu = xu3;
                c4205fb2 = c4205fb1;
                arrayList3 = new ArrayList();
                for (Object obj3 : arrayList2) {
                    if (!((Boolean) ((C7866tF2) obj3).Q).booleanValue()) {
                        arrayList3.add(obj3);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    arrayList2 = arrayList3;
                }
                it3 = arrayList2.iterator();
                if (it3.hasNext()) {
                    next = it3.next();
                    if (it3.hasNext()) {
                        j = ((C5547kc0) ((C7866tF2) next).O).b;
                        do {
                            next2 = it3.next();
                            j2 = ((C5547kc0) ((C7866tF2) next2).O).b;
                            if (j < j2) {
                                next = next2;
                                j = j2;
                            }
                        } while (it3.hasNext());
                    }
                } else {
                    next = null;
                }
                c7866tF2 = (C7866tF2) next;
                if (c7866tF2 != null) {
                    c6083mc0 = new C6083mc0(((C5547kc0) c7866tF2.O).b, (String) c7866tF2.P);
                } else {
                    c6083mc0 = null;
                }
                if ((!AbstractC8011tn2.o(str)) && jLongValue == 0) {
                    List list6 = AbstractC6619oc0.a;
                    lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() != 0 && !list.isEmpty()) {
                        it4 = list.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                c5547kc0 = (C5547kc0) it4.next();
                                List list7 = AbstractC6619oc0.a;
                                if (AbstractC6619oc0.a(c5547kc0.a)) {
                                    z = false;
                                    if (AbstractC5868ln2.x(c5547kc0.a.toLowerCase(Locale.ROOT), lowerCase, false)) {
                                        AbstractC3806e6.c("MUSIC favourite: dropped a cached guess that memory disowns");
                                        try {
                                            S72 s72D2 = c0976Jj2.d();
                                            c0352Dj1.R = c0976Jj2;
                                            c4205fb3 = c4205fb2;
                                            try {
                                                c0352Dj1.S = c4205fb3;
                                                c0352Dj1.T = c6083mc0;
                                                c0352Dj1.U = jLongValue;
                                                c0352Dj1.X = 3;
                                                objD = Ue3.b(C3809e62.a(S72.g, s72D2.a), new C5415k62(2, null), c0352Dj1);
                                                xu3 = xu;
                                                if (objD == xu3) {
                                                    return xu3;
                                                }
                                            } catch (Throwable unused3) {
                                                xu3 = xu;
                                            }
                                        } catch (Throwable unused4) {
                                            xu3 = xu;
                                            c4205fb3 = c4205fb2;
                                        }
                                        str = "";
                                        List list8 = AbstractC6619oc0.a;
                                        if (c6083mc0 == null) {
                                            if (!AbstractC8011tn2.o(str)) {
                                                c5279jc0 = new C5279jc0(AbstractC5868ln2.s0(str).toString(), 1);
                                            } else if (c6083mc0 != null) {
                                                c5279jc0 = new C5279jc0(c6083mc0.a, 2);
                                            } else {
                                                c5279jc0 = null;
                                            }
                                        } else if (!AbstractC8011tn2.o(str)) {
                                            c5279jc0 = new C5279jc0(AbstractC5868ln2.s0(str).toString(), 1);
                                        } else if (c6083mc0 != null) {
                                            c5279jc0 = new C5279jc0(c6083mc0.a, 2);
                                        } else {
                                            c5279jc0 = null;
                                        }
                                        if (c5279jc0 == null) {
                                            String str13 = c4205fb3.I;
                                            if (AbstractC8011tn2.o(str13)) {
                                            }
                                            c0352Dj1.R = null;
                                            c0352Dj1.S = null;
                                            c0352Dj1.T = null;
                                            c0352Dj1.X = 4;
                                            objD = c0976Jj2.g(str5, c0352Dj1);
                                            if (objD == xu3) {
                                                return xu3;
                                            }
                                            return objD;
                                        }
                                        File file2 = AbstractC3806e6.a;
                                        boolean z6 = !AbstractC8011tn2.o(str);
                                        if (c6083mc0 != null) {
                                            z3 = true;
                                        } else {
                                            z3 = z;
                                        }
                                        StringBuilder sb2 = new StringBuilder("MUSIC favourite from=");
                                        sb2.append(NK.o(c5279jc0.b));
                                        sb2.append(" saved=");
                                        sb2.append(z6);
                                        sb2.append(" memory=");
                                        AbstractC8442vP2.j(sb2, z3);
                                        String str14 = c4205fb3.I;
                                        if (AbstractC8011tn2.o(str14)) {
                                        }
                                        c0352Dj1.R = c5279jc0;
                                        c0352Dj1.S = null;
                                        c0352Dj1.T = null;
                                        c0352Dj1.X = 5;
                                        i7 = 1;
                                        objD = c0976Jj2.e(str5, c5279jc0.a, true, c0352Dj1);
                                        if (objD == xu3) {
                                            return xu3;
                                        }
                                        c5279jc1 = c5279jc0;
                                        JSONObject jSONObject3 = (JSONObject) objD;
                                        if (c5279jc1.b == i7) {
                                            str6 = "Settings me save kiya hua";
                                        } else {
                                            str6 = "jo user ne bataya tha";
                                        }
                                        return new JSONObject(jSONObject3.toString()).put("message", jSONObject3.optString("message") + " [Favourite gaana (" + str6 + "): \"" + c5279jc1.a + "\". User ko yahi naam batao. Agar wo bole ye galat hai, sahi naam set_music_preferences(favorite_song=…) se save karo.]");
                                    }
                                }
                                xu = xu;
                                c4205fb2 = c4205fb2;
                            }
                        }
                    }
                }
                xu3 = xu;
                c4205fb3 = c4205fb2;
                z = false;
                List list9 = AbstractC6619oc0.a;
                if (c6083mc0 == null) {
                    if (!AbstractC8011tn2.o(str)) {
                        c5279jc0 = new C5279jc0(AbstractC5868ln2.s0(str).toString(), 1);
                    } else if (c6083mc0 != null) {
                        c5279jc0 = new C5279jc0(c6083mc0.a, 2);
                    } else {
                        c5279jc0 = null;
                    }
                } else if (!AbstractC8011tn2.o(str)) {
                    c5279jc0 = new C5279jc0(AbstractC5868ln2.s0(str).toString(), 1);
                } else if (c6083mc0 != null) {
                    c5279jc0 = new C5279jc0(c6083mc0.a, 2);
                } else {
                    c5279jc0 = null;
                }
                if (c5279jc0 == null) {
                    String str15 = c4205fb3.I;
                    if (AbstractC8011tn2.o(str15)) {
                    }
                    c0352Dj1.R = null;
                    c0352Dj1.S = null;
                    c0352Dj1.T = null;
                    c0352Dj1.X = 4;
                    objD = c0976Jj2.g(str5, c0352Dj1);
                    if (objD == xu3) {
                        return xu3;
                    }
                    return objD;
                }
                File file3 = AbstractC3806e6.a;
                boolean z7 = !AbstractC8011tn2.o(str);
                if (c6083mc0 != null) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                StringBuilder sb3 = new StringBuilder("MUSIC favourite from=");
                sb3.append(NK.o(c5279jc0.b));
                sb3.append(" saved=");
                sb3.append(z7);
                sb3.append(" memory=");
                AbstractC8442vP2.j(sb3, z3);
                String str16 = c4205fb3.I;
                if (AbstractC8011tn2.o(str16)) {
                }
                c0352Dj1.R = c5279jc0;
                c0352Dj1.S = null;
                c0352Dj1.T = null;
                c0352Dj1.X = 5;
                i7 = 1;
                objD = c0976Jj2.e(str5, c5279jc0.a, true, c0352Dj1);
                if (objD == xu3) {
                    return xu3;
                }
                c5279jc1 = c5279jc0;
                JSONObject jSONObject4 = (JSONObject) objD;
                if (c5279jc1.b == i7) {
                    str6 = "Settings me save kiya hua";
                } else {
                    str6 = "jo user ne bataya tha";
                }
                return new JSONObject(jSONObject4.toString()).put("message", jSONObject4.optString("message") + " [Favourite gaana (" + str6 + "): \"" + c5279jc1.a + "\". User ko yahi naam batao. Agar wo bole ye galat hai, sahi naam set_music_preferences(favorite_song=…) se save karo.]");
            }
            c0976Jj1 = (C0976Jj1) c0352Dj1.R;
            Gg3.i(objD);
        }
        C4205fb1 c4205fb6 = (C4205fb1) objD;
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C0456Ej1 c0456Ej1 = new C0456Ej1(c0976Jj1, null);
        c0352Dj1.R = c0976Jj1;
        c0352Dj1.S = c4205fb6;
        c0352Dj1.X = 2;
        Object objH = AbstractC5030if3.h(executorC8203uX, c0456Ej1, c0352Dj1);
        if (objH == xu3) {
            return xu3;
        }
        c0976Jj2 = c0976Jj1;
        c4205fb1 = c4205fb6;
        objD = objH;
        C5911ly1 c5911ly2 = (C5911ly1) objD;
        jLongValue = ((Number) c5911ly2.O).longValue();
        list = (List) c5911ly2.P;
        str = c4205fb1.J;
        List list10 = AbstractC6619oc0.a;
        arrayList = new ArrayList();
        it = list.iterator();
        while (true) {
            zHasNext = it.hasNext();
            list2 = AbstractC6619oc0.b;
            if (zHasNext) {
                break;
                break;
            }
            next5 = it.next();
            str4 = ((C5547kc0) next5).a;
            lowerCase3 = str4.toLowerCase(Locale.ROOT);
            list3 = AbstractC6619oc0.a;
            if (!(list3 instanceof Collection)) {
                it11 = list3.iterator();
                while (it11.hasNext()) {
                    if (AbstractC5868ln2.x(lowerCase3, (String) it11.next(), false)) {
                        if (!(list2 instanceof Collection)) {
                            it12 = list2.iterator();
                            while (it12.hasNext()) {
                                if (AbstractC5868ln2.x(lowerCase3, (String) it12.next(), false)) {
                                    if (!AbstractC6619oc0.a(str4)) {
                                        break;
                                        break;
                                    }
                                    arrayList.add(next5);
                                    break;
                                    break;
                                }
                            }
                            break;
                            break;
                        }
                        it12 = list2.iterator();
                        while (it12.hasNext()) {
                            if (AbstractC5868ln2.x(lowerCase3, (String) it12.next(), false)) {
                                if (!AbstractC6619oc0.a(str4)) {
                                    break;
                                    break;
                                }
                                arrayList.add(next5);
                                break;
                                break;
                            }
                        }
                        break;
                        break;
                    }
                }
            } else {
                it11 = list3.iterator();
                while (it11.hasNext()) {
                    if (AbstractC5868ln2.x(lowerCase3, (String) it11.next(), false)) {
                        if (!(list2 instanceof Collection)) {
                            it12 = list2.iterator();
                            while (it12.hasNext()) {
                                if (AbstractC5868ln2.x(lowerCase3, (String) it12.next(), false)) {
                                    if (!AbstractC6619oc0.a(str4)) {
                                        break;
                                        break;
                                    }
                                    arrayList.add(next5);
                                    break;
                                    break;
                                }
                            }
                            break;
                            break;
                        }
                        it12 = list2.iterator();
                        while (it12.hasNext()) {
                            if (AbstractC5868ln2.x(lowerCase3, (String) it12.next(), false)) {
                                if (!AbstractC6619oc0.a(str4)) {
                                    break;
                                    break;
                                }
                                arrayList.add(next5);
                                break;
                                break;
                            }
                        }
                        break;
                        break;
                    }
                }
            }
        }
        arrayList2 = new ArrayList();
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            c5547kc1 = (C5547kc0) it2.next();
            str2 = c5547kc1.a;
            it5 = AbstractC9316yf3.o(0, str2.length()).iterator();
            do {
                if (it5.Q) {
                    next3 = null;
                    break;
                }
                next3 = it5.next();
            } while (!AbstractC6619oc0.b(((Number) next3).intValue(), str2));
            num = (Integer) next3;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            if (iIntValue >= 0) {
                i6 = iIntValue + 1;
                it10 = AbstractC9316yf3.o(i6, str2.length()).iterator();
                while (true) {
                    if (it10.Q) {
                        it6 = it2;
                        next4 = null;
                        break;
                    }
                    next4 = it10.next();
                    it6 = it2;
                    if (AbstractC6619oc0.b(((Number) next4).intValue(), str2)) {
                        break;
                        break;
                    }
                    it2 = it6;
                }
                num2 = (Integer) next4;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = -1;
                }
                if (iIntValue2 > i6) {
                    string = AbstractC5868ln2.s0(str2.substring(i6, iIntValue2)).toString();
                    length3 = string.length();
                    if (2 <= length3) {
                        string = null;
                    } else {
                        string = null;
                    }
                    xu2 = xu3;
                    c4205fb4 = c4205fb1;
                }
                if (string != null) {
                    List listD3 = AbstractC5868ln2.d0(c5547kc1.a.toLowerCase(Locale.ROOT), new char[]{' ', ',', '.', ':'}, 0, 6);
                    arrayList4 = new ArrayList();
                    while (r5.hasNext()) {
                        if (!AbstractC8011tn2.o((String) obj)) {
                            arrayList4.add(obj);
                        }
                    }
                    it8 = arrayList4.iterator();
                    i2 = 0;
                    while (true) {
                        if (it8.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        str3 = (String) it8.next();
                        it9 = it8;
                        if (AbstractC8011tn2.u(str3, "favourite", false)) {
                        }
                        i3 = i2;
                        break;
                        if (i3 >= 0) {
                            z2 = false;
                            break;
                        }
                        z2 = false;
                        break;
                        c7866tF3 = new C7866tF2(c5547kc1, string, Boolean.valueOf(z2));
                        i2++;
                        it8 = it9;
                    }
                } else {
                    c7866tF3 = null;
                }
                if (c7866tF3 != null) {
                    arrayList2.add(c7866tF3);
                }
                it2 = it6;
                xu3 = xu2;
                c4205fb1 = c4205fb4;
            } else {
                it6 = it2;
            }
            lowerCase2 = str2.toLowerCase(Locale.ROOT);
            it7 = list2.iterator();
            length = 0;
            i = -1;
            while (it7.hasNext()) {
                String str17 = (String) it7.next();
                Iterator it19 = it7;
                XU xu5 = xu3;
                C4205fb1 c4205fb7 = c4205fb1;
                iL = AbstractC5868ln2.L(lowerCase2, AbstractC5868ln2.s0(str17).toString(), 0, false, 6);
                if (iL < 0) {
                }
                xu3 = xu5;
                it7 = it19;
                c4205fb1 = c4205fb7;
            }
            xu2 = xu3;
            c4205fb4 = c4205fb1;
            if (i >= 0) {
                strX0 = AbstractC5868ln2.x0(AbstractC5868ln2.s0(str2.substring(i + length)).toString(), ':', '-', ' ');
                while (r4.hasNext()) {
                    if (AbstractC8011tn2.u(strX0.toLowerCase(Locale.ROOT), str11, false)) {
                        strX0 = strX0.substring(str11.length());
                    }
                }
                while (r4.hasNext()) {
                    if (AbstractC8011tn2.l(strX0.toLowerCase(Locale.ROOT), str12, false)) {
                        strX0 = AbstractC5868ln2.B(str12.length(), strX0);
                    }
                }
                string = AbstractC5868ln2.s0(strX0).toString();
                length2 = string.length();
                if (2 > length2) {
                    string = null;
                    break;
                }
                string = null;
                break;
            }
            string = null;
            break;
            if (string != null) {
                List listD4 = AbstractC5868ln2.d0(c5547kc1.a.toLowerCase(Locale.ROOT), new char[]{' ', ',', '.', ':'}, 0, 6);
                arrayList4 = new ArrayList();
                while (r5.hasNext()) {
                    if (!AbstractC8011tn2.o((String) obj)) {
                        arrayList4.add(obj);
                    }
                }
                it8 = arrayList4.iterator();
                i2 = 0;
                while (true) {
                    if (it8.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    str3 = (String) it8.next();
                    it9 = it8;
                    if (AbstractC8011tn2.u(str3, "favourite", false)) {
                    }
                    i3 = i2;
                    break;
                    if (i3 >= 0) {
                        z2 = false;
                        break;
                    }
                    z2 = false;
                    break;
                    c7866tF3 = new C7866tF2(c5547kc1, string, Boolean.valueOf(z2));
                    i2++;
                    it8 = it9;
                }
            } else {
                c7866tF3 = null;
            }
            if (c7866tF3 != null) {
                arrayList2.add(c7866tF3);
            }
            it2 = it6;
            xu3 = xu2;
            c4205fb1 = c4205fb4;
        }
        xu = xu3;
        c4205fb2 = c4205fb1;
        arrayList3 = new ArrayList();
        while (r3.hasNext()) {
            if (!((Boolean) ((C7866tF2) obj3).Q).booleanValue()) {
                arrayList3.add(obj3);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList2 = arrayList3;
        }
        it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            next = null;
        } else {
            next = it3.next();
            if (it3.hasNext()) {
                j = ((C5547kc0) ((C7866tF2) next).O).b;
                do {
                    next2 = it3.next();
                    j2 = ((C5547kc0) ((C7866tF2) next2).O).b;
                    if (j < j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it3.hasNext());
            }
        }
        c7866tF2 = (C7866tF2) next;
        if (c7866tF2 != null) {
            c6083mc0 = new C6083mc0(((C5547kc0) c7866tF2.O).b, (String) c7866tF2.P);
        } else {
            c6083mc0 = null;
        }
        if (!AbstractC8011tn2.o(str)) {
            List list11 = AbstractC6619oc0.a;
            lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.length() != 0) {
                it4 = list.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        c5547kc0 = (C5547kc0) it4.next();
                        List list12 = AbstractC6619oc0.a;
                        if (AbstractC6619oc0.a(c5547kc0.a)) {
                            z = false;
                            if (AbstractC5868ln2.x(c5547kc0.a.toLowerCase(Locale.ROOT), lowerCase, false)) {
                                AbstractC3806e6.c("MUSIC favourite: dropped a cached guess that memory disowns");
                                S72 s72D3 = c0976Jj2.d();
                                c0352Dj1.R = c0976Jj2;
                                c4205fb3 = c4205fb2;
                                c0352Dj1.S = c4205fb3;
                                c0352Dj1.T = c6083mc0;
                                c0352Dj1.U = jLongValue;
                                c0352Dj1.X = 3;
                                objD = Ue3.b(C3809e62.a(S72.g, s72D3.a), new C5415k62(2, null), c0352Dj1);
                                xu3 = xu;
                                if (objD == xu3) {
                                    return xu3;
                                }
                                str = "";
                                List list13 = AbstractC6619oc0.a;
                                if (c6083mc0 == null) {
                                    if (!AbstractC8011tn2.o(str)) {
                                        c5279jc0 = new C5279jc0(AbstractC5868ln2.s0(str).toString(), 1);
                                    } else if (c6083mc0 != null) {
                                        c5279jc0 = new C5279jc0(c6083mc0.a, 2);
                                    } else {
                                        c5279jc0 = null;
                                    }
                                } else if (!AbstractC8011tn2.o(str)) {
                                    c5279jc0 = new C5279jc0(AbstractC5868ln2.s0(str).toString(), 1);
                                } else if (c6083mc0 != null) {
                                    c5279jc0 = new C5279jc0(c6083mc0.a, 2);
                                } else {
                                    c5279jc0 = null;
                                }
                                if (c5279jc0 == null) {
                                    String str18 = c4205fb3.I;
                                    if (AbstractC8011tn2.o(str18)) {
                                    }
                                    c0352Dj1.R = null;
                                    c0352Dj1.S = null;
                                    c0352Dj1.T = null;
                                    c0352Dj1.X = 4;
                                    objD = c0976Jj2.g(str5, c0352Dj1);
                                    if (objD == xu3) {
                                        return xu3;
                                    }
                                    return objD;
                                }
                                File file4 = AbstractC3806e6.a;
                                boolean z8 = !AbstractC8011tn2.o(str);
                                if (c6083mc0 != null) {
                                    z3 = true;
                                } else {
                                    z3 = z;
                                }
                                StringBuilder sb4 = new StringBuilder("MUSIC favourite from=");
                                sb4.append(NK.o(c5279jc0.b));
                                sb4.append(" saved=");
                                sb4.append(z8);
                                sb4.append(" memory=");
                                AbstractC8442vP2.j(sb4, z3);
                                String str19 = c4205fb3.I;
                                if (AbstractC8011tn2.o(str19)) {
                                }
                                c0352Dj1.R = c5279jc0;
                                c0352Dj1.S = null;
                                c0352Dj1.T = null;
                                c0352Dj1.X = 5;
                                i7 = 1;
                                objD = c0976Jj2.e(str5, c5279jc0.a, true, c0352Dj1);
                                if (objD == xu3) {
                                    return xu3;
                                }
                                c5279jc1 = c5279jc0;
                                JSONObject jSONObject5 = (JSONObject) objD;
                                if (c5279jc1.b == i7) {
                                    str6 = "Settings me save kiya hua";
                                } else {
                                    str6 = "jo user ne bataya tha";
                                }
                                return new JSONObject(jSONObject5.toString()).put("message", jSONObject5.optString("message") + " [Favourite gaana (" + str6 + "): \"" + c5279jc1.a + "\". User ko yahi naam batao. Agar wo bole ye galat hai, sahi naam set_music_preferences(favorite_song=…) se save karo.]");
                            }
                        }
                        xu = xu;
                        c4205fb2 = c4205fb2;
                    }
                }
            }
        }
        xu3 = xu;
        c4205fb3 = c4205fb2;
        z = false;
        List list14 = AbstractC6619oc0.a;
        if (c6083mc0 == null) {
            if (!AbstractC8011tn2.o(str)) {
                c5279jc0 = new C5279jc0(AbstractC5868ln2.s0(str).toString(), 1);
            } else if (c6083mc0 != null) {
                c5279jc0 = new C5279jc0(c6083mc0.a, 2);
            } else {
                c5279jc0 = null;
            }
        } else if (!AbstractC8011tn2.o(str)) {
            c5279jc0 = new C5279jc0(AbstractC5868ln2.s0(str).toString(), 1);
        } else if (c6083mc0 != null) {
            c5279jc0 = new C5279jc0(c6083mc0.a, 2);
        } else {
            c5279jc0 = null;
        }
        if (c5279jc0 == null) {
            String str110 = c4205fb3.I;
            if (AbstractC8011tn2.o(str110)) {
            }
            c0352Dj1.R = null;
            c0352Dj1.S = null;
            c0352Dj1.T = null;
            c0352Dj1.X = 4;
            objD = c0976Jj2.g(str5, c0352Dj1);
            if (objD == xu3) {
                return xu3;
            }
            return objD;
        }
        File file5 = AbstractC3806e6.a;
        boolean z9 = !AbstractC8011tn2.o(str);
        if (c6083mc0 != null) {
            z3 = true;
        } else {
            z3 = z;
        }
        StringBuilder sb5 = new StringBuilder("MUSIC favourite from=");
        sb5.append(NK.o(c5279jc0.b));
        sb5.append(" saved=");
        sb5.append(z9);
        sb5.append(" memory=");
        AbstractC8442vP2.j(sb5, z3);
        String str111 = c4205fb3.I;
        if (AbstractC8011tn2.o(str111)) {
        }
        c0352Dj1.R = c5279jc0;
        c0352Dj1.S = null;
        c0352Dj1.T = null;
        c0352Dj1.X = 5;
        i7 = 1;
        objD = c0976Jj2.e(str5, c5279jc0.a, true, c0352Dj1);
        if (objD == xu3) {
            return xu3;
        }
        c5279jc1 = c5279jc0;
        JSONObject jSONObject6 = (JSONObject) objD;
        if (c5279jc1.b == i7) {
            str6 = "Settings me save kiya hua";
        } else {
            str6 = "jo user ne bataya tha";
        }
        return new JSONObject(jSONObject6.toString()).put("message", jSONObject6.optString("message") + " [Favourite gaana (" + str6 + "): \"" + c5279jc1.a + "\". User ko yahi naam batao. Agar wo bole ye galat hai, sahi naam set_music_preferences(favorite_song=…) se save karo.]");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:89:0x0211  */
    /* JADX WARN: Code duplicated, block: B:90:0x0221  */
    /* JADX WARN: Code duplicated, block: B:93:0x0229  */
    /* JADX WARN: Code duplicated, block: B:94:0x022d  */
    public final Object g(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0560Fj1 c0560Fj1;
        String str2;
        C0976Jj1 c0976Jj1;
        Object next;
        C0976Jj1 c0976Jj2;
        Object next2;
        C5815lc0 c5815lc0;
        C5815lc0 c5815lc1;
        JSONObject jSONObject;
        String strL;
        String str3;
        if (interfaceC4174fU instanceof C0560Fj1) {
            c0560Fj1 = (C0560Fj1) interfaceC4174fU;
            int i = c0560Fj1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0560Fj1.V = i - Integer.MIN_VALUE;
            } else {
                c0560Fj1 = new C0560Fj1(this, interfaceC4174fU);
            }
        } else {
            c0560Fj1 = new C0560Fj1(this, interfaceC4174fU);
        }
        Object objH = c0560Fj1.T;
        XU xu = XU.O;
        int i2 = c0560Fj1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = c0560Fj1.S;
                c0976Jj1 = (C0976Jj1) c0560Fj1.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5815lc1 = (C5815lc0) c0560Fj1.R;
                Gg3.i(objH);
            }
            jSONObject = (JSONObject) objH;
            if (c5815lc1.c) {
                strL = AbstractC3708dj.l(new StringBuilder("sabse zyada chalaya gaana ("), c5815lc1.b, " baar)");
            } else {
                strL = "pichhli baar chalaya gaana";
            }
            if (jSONObject.optBoolean("success")) {
                str3 = "ye lagaya";
            } else {
                str3 = "ye chalane ki koshish ki (upar likha hai chala ya nahi)";
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            String strOptString = jSONObject.optString("message");
            StringBuilder sb = new StringBuilder();
            sb.append(strOptString);
            sb.append(" [Favourite save NAHI hai, isliye ye tumhara ");
            sb.append(strL);
            sb.append(" hai: \"");
            return jSONObject2.put("message", AbstractC1329Mu.j(sb, c5815lc1.a, "\". User ko seedha batao ki favourite pata nahi tha isliye ", str3, "; unka favourite kaunsa hai poochh lo aur bataayein to set_music_preferences(favorite_song=…) se save karo.]"));
        }
        Gg3.i(objH);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C0664Gj1 c0664Gj1 = new C0664Gj1(this, null);
        c0560Fj1.R = this;
        c0560Fj1.S = str;
        c0560Fj1.V = 1;
        objH = AbstractC5030if3.h(executorC8203uX, c0664Gj1, c0560Fj1);
        if (objH == xu) {
            return xu;
        }
        str2 = str;
        c0976Jj1 = this;
        List list = (List) objH;
        List list2 = AbstractC6619oc0.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C6351nc0 c6351nc0 = (C6351nc0) obj;
            if (!AbstractC8011tn2.o(c6351nc0.a)) {
                long j = jCurrentTimeMillis - 5184000000L;
                long j2 = c6351nc0.b;
                if (j <= j2 && j2 <= jCurrentTimeMillis) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            c0976Jj2 = c0976Jj1;
            c5815lc0 = null;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : arrayList) {
                String strQ = AbstractC6552oM.Q(AbstractC0094Ax.o("\\s+", 0, AbstractC5868ln2.s0(((C6351nc0) obj2).a).toString().toLowerCase(Locale.ROOT)), " ", null, null, null, 62);
                Object arrayList2 = linkedHashMap.get(strQ);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(strQ, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            List list3 = (List) AbstractC6552oM.X(linkedHashMap.values(), new C0002Aa(new BT(14), 6));
            Iterator it = list3.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long j3 = ((C6351nc0) next).b;
                    while (true) {
                        Object next3 = it.next();
                        c0976Jj2 = c0976Jj1;
                        long j4 = ((C6351nc0) next3).b;
                        if (j3 < j4) {
                            j3 = j4;
                            next = next3;
                        }
                        if (!it.hasNext()) {
                            break;
                        }
                        c0976Jj1 = c0976Jj2;
                    }
                } else {
                    c0976Jj2 = c0976Jj1;
                }
            } else {
                c0976Jj2 = c0976Jj1;
                next = null;
            }
            C6351nc0 c6351nc1 = (C6351nc0) next;
            if (list3.size() >= 2) {
                c5815lc0 = new C5815lc0(AbstractC5868ln2.s0(c6351nc1.a).toString(), list3.size(), true);
            } else {
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (it2.hasNext()) {
                        long j5 = ((C6351nc0) next2).b;
                        do {
                            Object next4 = it2.next();
                            long j6 = ((C6351nc0) next4).b;
                            if (j5 < j6) {
                                next2 = next4;
                                j5 = j6;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next2 = null;
                }
                c5815lc0 = new C5815lc0(AbstractC5868ln2.s0(((C6351nc0) next2).a).toString(), 1, false);
            }
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("MUSIC favourite none history=" + list.size() + " pick=" + (c5815lc0 != null ? c5815lc0.c ? "most_played" : "last_played" : "none"));
        if (c5815lc0 == null) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Tumhara favourite gaana mujhe pata nahi — na Settings me set hai, na tumne bataya hai, aur abhi tak koi gaana bhi nahi chalaya. User se poochho kaunsa chalau; agar unhone bas 'koi gaana' maanga tha to unki pasand ka koi mashhoor gaana play_song se khud chala do. Favourite bataayein to set_music_preferences(favorite_song=…) se save karo.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        c0560Fj1.R = c5815lc0;
        c0560Fj1.S = null;
        c0560Fj1.V = 2;
        objH = c0976Jj2.e(str2, c5815lc0.a, false, c0560Fj1);
        if (objH == xu) {
            return xu;
        }
        c5815lc1 = c5815lc0;
        jSONObject = (JSONObject) objH;
        if (c5815lc1.c) {
            strL = AbstractC3708dj.l(new StringBuilder("sabse zyada chalaya gaana ("), c5815lc1.b, " baar)");
        } else {
            strL = "pichhli baar chalaya gaana";
        }
        if (jSONObject.optBoolean("success")) {
            str3 = "ye lagaya";
        } else {
            str3 = "ye chalane ki koshish ki (upar likha hai chala ya nahi)";
        }
        JSONObject jSONObject3 = new JSONObject(jSONObject.toString());
        String strOptString2 = jSONObject.optString("message");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strOptString2);
        sb2.append(" [Favourite save NAHI hai, isliye ye tumhara ");
        sb2.append(strL);
        sb2.append(" hai: \"");
        return jSONObject3.put("message", AbstractC1329Mu.j(sb2, c5815lc1.a, "\". User ko seedha batao ki favourite pata nahi tha isliye ", str3, "; unka favourite kaunsa hai poochh lo aur bataayein to set_music_preferences(favorite_song=…) se save karo.]"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0768Hj1 c0768Hj1;
        C0976Jj1 c0976Jj1;
        if (interfaceC4174fU instanceof C0768Hj1) {
            c0768Hj1 = (C0768Hj1) interfaceC4174fU;
            int i = c0768Hj1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0768Hj1.V = i - Integer.MIN_VALUE;
            } else {
                c0768Hj1 = new C0768Hj1(this, interfaceC4174fU);
            }
        } else {
            c0768Hj1 = new C0768Hj1(this, interfaceC4174fU);
        }
        Object objD = c0768Hj1.T;
        XU xu = XU.O;
        int i2 = c0768Hj1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c0768Hj1.S;
                c0976Jj1 = c0768Hj1.R;
                Gg3.i(objD);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objD);
            }
        }
        Gg3.i(objD);
        if (AbstractC8011tn2.o(str)) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa gaana chalau? Naam batao.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        S72 s72D = d();
        c0768Hj1.R = this;
        c0768Hj1.S = str;
        c0768Hj1.V = 1;
        objD = AbstractC7301r83.d(s72D.f, c0768Hj1);
        if (objD == xu) {
            return xu;
        }
        c0976Jj1 = this;
        String str2 = ((C4205fb1) objD).I;
        if (AbstractC8011tn2.o(str2)) {
            str2 = "youtube";
        }
        c0768Hj1.R = null;
        c0768Hj1.S = null;
        c0768Hj1.V = 2;
        objD = c0976Jj1.e(str2, str, true, c0768Hj1);
        return objD == xu ? xu : objD;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:45:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0130  */
    /* JADX WARN: Code duplicated, block: B:50:0x0157  */
    /* JADX WARN: Code duplicated, block: B:53:0x0164  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object i(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0872Ij1 c0872Ij1;
        String str3;
        C0976Jj1 c0976Jj1;
        Object next;
        String str4;
        ArrayList arrayList;
        S72 s72D;
        String string;
        List list;
        String str5;
        ArrayList arrayList2;
        List list2;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C0872Ij1) {
            c0872Ij1 = (C0872Ij1) interfaceC4174fU;
            int i = c0872Ij1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0872Ij1.X = i - Integer.MIN_VALUE;
            } else {
                c0872Ij1 = new C0872Ij1(this, interfaceC4174fU);
            }
        } else {
            c0872Ij1 = new C0872Ij1(this, interfaceC4174fU);
        }
        Object obj = c0872Ij1.V;
        XU xu = XU.O;
        int i2 = c0872Ij1.X;
        Map map = c;
        if (i2 != 0) {
            if (i2 == 1) {
                str4 = c0872Ij1.U;
                ArrayList arrayList3 = c0872Ij1.T;
                str3 = (String) c0872Ij1.S;
                c0976Jj1 = (C0976Jj1) c0872Ij1.R;
                Gg3.i(obj);
                arrayList2 = arrayList3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list3 = (List) c0872Ij1.S;
                str5 = (String) c0872Ij1.R;
                Gg3.i(obj);
                list = list3;
            }
            list.add("favorite gaana \"" + AbstractC5868ln2.s0(str5).toString() + "\"");
            list2 = list;
            if (!list2.isEmpty()) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Set kar diya: ", AbstractC6552oM.Q(list2, " aur ", null, null, null, 62), " ✅"), true);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Kya set karu — default app ya favorite gaana?", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        Gg3.i(obj);
        ArrayList arrayList4 = new ArrayList();
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (!AbstractC8011tn2.o(lowerCase)) {
            Iterator it = map.keySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b((String) next, lowerCase));
            String str6 = (String) next;
            str4 = str6 == null ? (String) d.get(lowerCase) : str6;
            if (str4 == null) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Music app youtube_music, spotify, gaana ya youtube me se hona chahiye.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            S72 s72D2 = d();
            c0872Ij1.R = this;
            c0872Ij1.S = str2;
            c0872Ij1.T = arrayList4;
            c0872Ij1.U = str4;
            c0872Ij1.X = 1;
            if (Ue3.b(C3809e62.a(S72.g, s72D2.a), new Y62(str4, null), c0872Ij1) == xu) {
                return xu;
            }
            str3 = str2;
            c0976Jj1 = this;
            arrayList2 = arrayList4;
        } else {
            str3 = str2;
            c0976Jj1 = this;
            arrayList = arrayList4;
        }
        list2 = arrayList;
        if (!AbstractC8011tn2.o(str3)) {
            s72D = c0976Jj1.d();
            string = AbstractC5868ln2.s0(str3).toString();
            c0872Ij1.R = str3;
            c0872Ij1.S = arrayList;
            c0872Ij1.T = null;
            c0872Ij1.U = null;
            c0872Ij1.X = 2;
            if (Ue3.b(C3809e62.a(S72.g, s72D.a), new C3279c72(string, null), c0872Ij1) == xu) {
                return xu;
            }
            list = arrayList;
            str5 = str3;
            list.add("favorite gaana \"" + AbstractC5868ln2.s0(str5).toString() + "\"");
            list2 = list;
        }
        if (!list2.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Set kar diya: ", AbstractC6552oM.Q(list2, " aur ", null, null, null, 62), " ✅"), true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Kya set karu — default app ya favorite gaana?", false);
        if (!AbstractC8011tn2.o("needs_input")) {
            jSONObjectR.put("_reason", "needs_input");
        }
        return jSONObjectR;
        arrayList2.add("default app " + ((C0040Aj1) map.get(str4)).a);
        arrayList = arrayList2;
        list2 = arrayList;
        if (!AbstractC8011tn2.o(str3)) {
            s72D = c0976Jj1.d();
            string = AbstractC5868ln2.s0(str3).toString();
            c0872Ij1.R = str3;
            c0872Ij1.S = arrayList;
            c0872Ij1.T = null;
            c0872Ij1.U = null;
            c0872Ij1.X = 2;
            if (Ue3.b(C3809e62.a(S72.g, s72D.a), new C3279c72(string, null), c0872Ij1) == xu) {
                return xu;
            }
            list = arrayList;
            str5 = str3;
            list.add("favorite gaana \"" + AbstractC5868ln2.s0(str5).toString() + "\"");
            list2 = list;
        }
        if (!list2.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Set kar diya: ", AbstractC6552oM.Q(list2, " aur ", null, null, null, 62), " ✅"), true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Kya set karu — default app ya favorite gaana?", false);
        if (!AbstractC8011tn2.o("needs_input")) {
            jSONObjectR.put("_reason", "needs_input");
        }
        return jSONObjectR;
    }
}
