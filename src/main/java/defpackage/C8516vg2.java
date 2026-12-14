package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.provider.CalendarContract;
import android.provider.CallLog;
import android.telecom.TelecomManager;
import com.getmaya.android.automation.MayaNotificationListener;
import java.io.File;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: vg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8516vg2 implements InterfaceC3035bC2 {
    public static final C6909pg2 d = new C6909pg2();
    public final /* synthetic */ int a;
    public final Context b;
    public final List c;

    public C8516vg2(Context context, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = context;
                this.c = AbstractC6820pM.i("set_alarm", "set_timer", "cancel_alarm", "cancel_timer");
                break;
            case 2:
                this.b = context;
                this.c = Collections.singletonList("install_apk");
                break;
            case 3:
                this.b = context;
                this.c = AbstractC6820pM.i("export_backup", "backup_status");
                break;
            case 4:
                this.b = context;
                this.c = AbstractC6820pM.i("answer_call", "reject_call", "end_call", "call_speaker", "call_history", "block_number");
                break;
            case 5:
                this.b = context;
                this.c = AbstractC6820pM.i("save_contact", "edit_contact");
                break;
            case 6:
                this.b = context;
                this.c = AbstractC6820pM.i("set_driving_mode", "get_driving_mode");
                break;
            case 7:
                this.b = context;
                this.c = Collections.singletonList("listen_mode");
                break;
            case 8:
                this.b = context;
                this.c = Collections.singletonList("get_now_playing");
                break;
            case 9:
                this.b = context;
                this.c = AbstractC6820pM.i("spotify_play", "recent_songs");
                break;
            case 10:
                this.b = context;
                this.c = AbstractC6820pM.i("get_current_time", "show_alarms", "add_calendar_event");
                break;
            default:
                this.b = context;
                this.c = AbstractC6820pM.i("snakes_start", "snakes_roll", "snakes_status", "snakes_quit");
                break;
        }
    }

    public static String B(C4499gg2 c4499gg2) {
        if (c4499gg2.b()) {
            return "";
        }
        int i = c4499gg2.c;
        if (i == 0) {
            return "Ab Boss ki baari.";
        }
        List list = AbstractC9320yg2.a;
        C8511vf2 c8511vf2 = C8511vf2.a;
        return AbstractC6079mb1.e("Ab ", AbstractC9320yg2.m(i, C8511vf2.l(c4499gg2.a)), " ki baari (app khud phenkega).");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #1 {all -> 0x0073, blocks: (B:4:0x0029, B:6:0x0030, B:8:0x0036, B:15:0x004c, B:16:0x0051, B:22:0x005a, B:24:0x0065, B:49:0x0098, B:34:0x0077, B:44:0x008f, B:48:0x0096, B:43:0x0089, B:40:0x0083), top: B:59:0x0029, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList d(C8516vg2 c8516vg2, int i, EnumC6169mw enumC6169mw) {
        String str;
        Object nu1;
        c8516vg2.getClass();
        ArrayList arrayList = new ArrayList(i);
        Context context = c8516vg2.b;
        Cursor cursorQuery = context.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "name", "type", "date", "duration"}, null, null, "date DESC");
        if (cursorQuery != null) {
            while (true) {
                try {
                    Object obj = null;
                    if (arrayList.size() >= i || !cursorQuery.moveToNext()) {
                        break;
                    }
                    int i2 = cursorQuery.getInt(2);
                    int iOrdinal = enumC6169mw.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                if (iOrdinal != 3) {
                                    throw new C6288nN();
                                }
                                if (i2 == 2) {
                                }
                                try {
                                    throw th;
                                } catch (Throwable th) {
                                    AbstractC8254uh3.a(cursorQuery, th);
                                    throw th;
                                }
                            }
                            if (i2 == 1 || i2 == 7) {
                            }
                        } else if (i2 == 3) {
                        }
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        if (string != null) {
                            if (!AbstractC8011tn2.o(string)) {
                                str = string;
                            } else {
                                str = null;
                            }
                            if (str != null) {
                                try {
                                    nu1 = AbstractC6652oi3.j(context, str);
                                } catch (Throwable th2) {
                                    nu1 = new NU1(th2);
                                }
                                if (nu1 instanceof NU1) {
                                    obj = nu1;
                                }
                                obj = (String) obj;
                            }
                        }
                        arrayList.add(new C0294Cv(obj, string, i2, cursorQuery.getLong(3), cursorQuery.getLong(4)));
                    } else {
                        if (!(!AbstractC8011tn2.o(string2))) {
                            string2 = null;
                        }
                        if (string2 != null) {
                            obj = string2;
                        } else if (string != null) {
                            if (!AbstractC8011tn2.o(string)) {
                                str = string;
                            } else {
                                str = null;
                            }
                            if (str != null) {
                                nu1 = AbstractC6652oi3.j(context, str);
                                if (nu1 instanceof NU1) {
                                    obj = nu1;
                                }
                                obj = (String) obj;
                            }
                        }
                        arrayList.add(new C0294Cv(obj, string, i2, cursorQuery.getLong(3), cursorQuery.getLong(4)));
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            AbstractC8254uh3.a(cursorQuery, null);
        }
        return arrayList;
    }

    public static String g(boolean z) {
        return z ? "Board Boss ke saamne screen pe hai (isi app me)." : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri app mat kholna.";
    }

    private final Object k(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        Object next;
        String string;
        JSONObject jSONObject2;
        String string2;
        if (!AbstractC2894ag3.b(str, "get_now_playing")) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
        Context context = this.b;
        if (!C7324rE0.z(context)) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Gaana padhne ke liye notification access ON karni padegi (Permissions screen) — uske bina active media session nahi mil sakti.", false);
            if (AbstractC8011tn2.o("needs_permission")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "needs_permission");
            return jSONObjectR;
        }
        try {
            List<MediaController> activeSessions = ((MediaSessionManager) context.getSystemService("media_session")).getActiveSessions(new ComponentName(context, (Class<?>) MayaNotificationListener.class));
            Iterator<T> it = activeSessions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PlaybackState playbackState = ((MediaController) next).getPlaybackState();
                if (playbackState != null && playbackState.getState() == 3) {
                    break;
                }
            }
            MediaController mediaController = (MediaController) next;
            if (mediaController == null && (mediaController = (MediaController) AbstractC6552oM.K(activeSessions)) == null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("success", false);
                jSONObject3.put("message", "Abhi koi gaana/media chalta hua nahi mila.");
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObject3.put("_reason", "nothing_to_do");
                }
                return jSONObject3;
            }
            MediaMetadata metadata = mediaController.getMetadata();
            String string3 = (metadata == null || (string2 = metadata.getString("android.media.metadata.TITLE")) == null) ? null : AbstractC5868ln2.s0(string2).toString();
            String str2 = "";
            if (string3 == null) {
                string3 = "";
            }
            if (metadata == null || (string = metadata.getString("android.media.metadata.ARTIST")) == null) {
                string = metadata != null ? metadata.getString("android.media.metadata.ALBUM_ARTIST") : null;
            }
            String string4 = string != null ? AbstractC5868ln2.s0(string).toString() : null;
            if (string4 == null) {
                string4 = "";
            }
            String packageName = mediaController.getPackageName();
            if (packageName == null) {
                packageName = "media app";
            } else {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    packageName = packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString();
                } catch (Exception unused) {
                }
            }
            PlaybackState playbackState2 = mediaController.getPlaybackState();
            boolean z = playbackState2 != null && playbackState2.getState() == 3;
            if (AbstractC8011tn2.o(string3)) {
                String str3 = packageName + " me kuch chal raha hai par track ka naam nahi mila.";
                jSONObject2 = new JSONObject();
                jSONObject2.put("success", true);
                jSONObject2.put("message", str3);
            } else {
                MH1.f.i(context).a(string3, string4, "now_playing");
                if (!AbstractC8011tn2.o(string4)) {
                    str2 = " — " + string4;
                }
                String str4 = "Abhi " + string3 + str2 + " " + (z ? "chal raha hai" : "paused hai") + " (" + packageName + ").";
                jSONObject2 = new JSONObject();
                jSONObject2.put("success", true);
                jSONObject2.put("message", str4);
            }
            return jSONObject2;
        } catch (SecurityException unused2) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Media session padhne ki permission nahi mili — notification access dobara check karo.", false);
            if (AbstractC8011tn2.o("needs_permission")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "needs_permission");
            return jSONObjectR2;
        } catch (Exception e) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Gaana padh nahi paya (", e.getMessage(), ")."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "error");
            return jSONObjectR3;
        }
    }

    private final Object l(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        List listM0;
        String strQ;
        boolean z;
        JSONObject jSONObjectR;
        boolean zB = AbstractC2894ag3.b(str, "spotify_play");
        Context context = this.b;
        C8128uE0 c8128uE0 = MH1.f;
        if (!zB) {
            if (!AbstractC2894ag3.b(str, "recent_songs")) {
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
            }
            MH1 mh1I = c8128uE0.i(context);
            synchronized (mh1I.c) {
                listM0 = AbstractC6552oM.m0(20, mh1I.f());
            }
            if (listM0.isEmpty()) {
                strQ = "Abhi tak koi gaana history me nahi hai.";
            } else {
                strQ = AbstractC6552oM.Q(AbstractC6552oM.e0(listM0), "\n", null, null, new C2225Vk(new SimpleDateFormat("dd MMM HH:mm", Locale.getDefault()), 3), 30);
            }
            return AbstractC0094Ax.r("success", "message", strQ, true);
        }
        String string = jSONObject.getString("query");
        c8128uE0.i(context).a(string, "", "spotify");
        if (AbstractC8011tn2.o(string)) {
            z = false;
        } else {
            Intent intent = new Intent("android.media.action.MEDIA_PLAY_FROM_SEARCH");
            intent.putExtra("query", string);
            intent.putExtra("android.intent.extra.focus", "vnd.android.cursor.item/*");
            intent.setPackage("com.spotify.music");
            intent.addFlags(268435456);
            try {
                context.startActivity(intent);
                z = true;
            } catch (Exception unused) {
                z = false;
            }
        }
        if (z) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Spotify pe '", string, "' chalu kar diya 🎧"), true);
        }
        try {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("spotify:search:" + Uri.encode(string))).setPackage("com.spotify.music").addFlags(268435456));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", true);
                jSONObject2.put("message", "Spotify pe '" + string + "' khol diya 🎧 — gaana tap karke chala lo.");
                return jSONObject2;
            } catch (Exception e) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Spotify khol nahi paya (", e.getMessage(), ")."), false);
                return jSONObjectR;
            }
        } catch (Exception unused2) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://open.spotify.com/search/" + Uri.encode(string))).addFlags(268435456));
            String str2 = "Spotify app nahi mila, web pe '" + string + "' khol diya 🎧";
            jSONObjectR = new JSONObject();
            jSONObjectR.put("success", true);
            jSONObjectR.put("message", str2);
            return jSONObjectR;
        }
    }

    public static long o(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(11, i);
        calendar.set(12, i2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= timeInMillis) {
            calendar.add(6, 1);
        }
        return calendar.getTimeInMillis();
    }

    public static boolean q(AudioManager audioManager) {
        Object nu1;
        boolean zIsSpeakerphoneOn;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                AudioDeviceInfo communicationDevice = audioManager.getCommunicationDevice();
                zIsSpeakerphoneOn = false;
                if (communicationDevice != null && communicationDevice.getType() == 2) {
                    zIsSpeakerphoneOn = true;
                }
            } else {
                zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
            }
            nu1 = Boolean.valueOf(zIsSpeakerphoneOn);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object A(AudioManager audioManager, InterfaceC4174fU interfaceC4174fU) {
        C1333Mv c1333Mv;
        C8516vg2 c8516vg2;
        Object nu1;
        List list;
        Object next;
        if (interfaceC4174fU instanceof C1333Mv) {
            c1333Mv = (C1333Mv) interfaceC4174fU;
            int i = c1333Mv.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1333Mv.V = i - Integer.MIN_VALUE;
            } else {
                c1333Mv = new C1333Mv(this, interfaceC4174fU);
            }
        } else {
            c1333Mv = new C1333Mv(this, interfaceC4174fU);
        }
        Object objE = c1333Mv.T;
        XU xu = XU.O;
        int i2 = c1333Mv.V;
        if (i2 != 0) {
            if (i2 == 1) {
                audioManager = c1333Mv.S;
                c8516vg2 = c1333Mv.R;
                Gg3.i(objE);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objE);
            }
        }
        Gg3.i(objE);
        C0402Dw c0402Dw = C0402Dw.a;
        C0402Dw.d(this.b);
        if (Build.VERSION.SDK_INT < 31) {
            try {
                audioManager.setSpeakerphoneOn(false);
            } catch (Throwable unused) {
            }
        }
        c1333Mv.R = this;
        c1333Mv.S = audioManager;
        c1333Mv.V = 1;
        objE = e(audioManager, false, 500L, c1333Mv);
        if (objE == xu) {
            return xu;
        }
        c8516vg2 = this;
        AudioManager audioManager2 = audioManager;
        if (((Boolean) objE).booleanValue()) {
            return Boolean.TRUE;
        }
        try {
            Object systemService = c8516vg2.b.getSystemService("telecom");
            TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
            nu1 = telecomManager != null ? telecomManager.getDefaultDialerPackage() : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
        A91 a91N = C7324rE0.n(new R8((String) nu1, 3));
        if (a91N != null && (list = a91N.b) != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List list2 = AbstractC1081Kj2.a;
            } while (AbstractC1081Kj2.a(((C9448z91) next).a, new C0769Hj2((Set) null, (Set) null, 7)) != EnumC0873Ij2.P);
            C9448z91 c9448z91 = (C9448z91) next;
            if (c9448z91 != null) {
                PendingIntent pendingIntent = c9448z91.b;
                if (pendingIntent != null) {
                    try {
                        pendingIntent.send();
                    } catch (Throwable unused2) {
                    }
                }
                if (pendingIntent != null) {
                    c1333Mv.R = null;
                    c1333Mv.S = null;
                    c1333Mv.V = 2;
                    objE = c8516vg2.e(audioManager2, false, 1500L, c1333Mv);
                    return objE == xu ? xu : objE;
                }
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
        }
        return this.c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:151:0x0391  */
    /* JADX WARN: Code duplicated, block: B:160:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:178:0x0408  */
    /* JADX WARN: Code duplicated, block: B:189:0x0443  */
    /* JADX WARN: Code duplicated, block: B:426:0x099e  */
    /* JADX WARN: Code duplicated, block: B:486:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:497:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0299  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7177qg2 c7177qg2;
        C8516vg2 c8516vg2;
        boolean z;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        String strF;
        C2201Ve c2201Ve;
        C8516vg2 c8516vg3;
        JSONObject jSONObjectR3;
        String strE;
        C1126Kv c1126Kv;
        JSONObject jSONObjectR4;
        C8516vg2 c8516vg4;
        C3488cv c3488cv;
        JSONObject jSONObjectJ;
        String str2;
        String str3 = str;
        JSONObject jSONObject2 = jSONObject;
        switch (this.a) {
            case 0:
                if (interfaceC4174fU instanceof C7177qg2) {
                    c7177qg2 = (C7177qg2) interfaceC4174fU;
                    int i = c7177qg2.W;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c7177qg2.W = i - Integer.MIN_VALUE;
                    } else {
                        c7177qg2 = new C7177qg2(this, interfaceC4174fU);
                    }
                } else {
                    c7177qg2 = new C7177qg2(this, interfaceC4174fU);
                }
                Object objY = c7177qg2.U;
                XU xu = XU.O;
                int i2 = c7177qg2.W;
                if (i2 != 0) {
                    if (i2 == 1) {
                        JSONObject jSONObject3 = c7177qg2.T;
                        String str4 = c7177qg2.S;
                        c8516vg2 = c7177qg2.R;
                        Gg3.i(objY);
                        jSONObject2 = jSONObject3;
                        str3 = str4;
                    } else {
                        if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(objY);
                    }
                    return objY;
                }
                Gg3.i(objY);
                C8511vf2 c8511vf2 = C8511vf2.a;
                c7177qg2.R = this;
                c7177qg2.S = str3;
                c7177qg2.T = jSONObject2;
                c7177qg2.W = 1;
                if (c8511vf2.c(this.b, c7177qg2) == xu) {
                    return xu;
                }
                c8516vg2 = this;
                switch (str3.hashCode()) {
                    case -1913667970:
                        if (str3.equals("snakes_status")) {
                            c7177qg2.R = null;
                            c7177qg2.S = null;
                            c7177qg2.T = null;
                            c7177qg2.W = 4;
                            objY = c8516vg2.y(c7177qg2);
                            if (objY == xu) {
                                return xu;
                            }
                            return objY;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), false);
                    case 467223515:
                        if (str3.equals("snakes_quit")) {
                            c7177qg2.R = null;
                            c7177qg2.S = null;
                            c7177qg2.T = null;
                            c7177qg2.W = 5;
                            objY = c8516vg2.s(c7177qg2);
                            if (objY == xu) {
                                return xu;
                            }
                            return objY;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), false);
                    case 467247625:
                        if (str3.equals("snakes_roll")) {
                            c7177qg2.R = null;
                            c7177qg2.S = null;
                            c7177qg2.T = null;
                            c7177qg2.W = 3;
                            objY = c8516vg2.t(jSONObject2, c7177qg2);
                            if (objY == xu) {
                                return xu;
                            }
                            return objY;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), false);
                    case 1600836694:
                        if (str3.equals("snakes_start")) {
                            c7177qg2.R = null;
                            c7177qg2.S = null;
                            c7177qg2.T = null;
                            c7177qg2.W = 2;
                            objY = c8516vg2.v(jSONObject2, c7177qg2);
                            if (objY == xu) {
                                return xu;
                            }
                            return objY;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), false);
                }
            case 1:
                int iHashCode = str.hashCode();
                Context context = this.b;
                switch (iHashCode) {
                    case -1493317556:
                        z = false;
                        if (str3.equals("cancel_alarm")) {
                            return j(jSONObject2.has("hour") ? new Integer(jSONObject2.getInt("hour")) : null, jSONObject2.optInt("minute", 0), jSONObject2.optString("label"), jSONObject2.optBoolean("all", false), interfaceC4174fU);
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), z);
                    case -1475848896:
                        if (str3.equals("cancel_timer")) {
                            Intent intent = new Intent("android.intent.action.DISMISS_TIMER");
                            intent.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                            intent.addFlags(268435456);
                            try {
                                context.startActivity(intent);
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("success", true);
                                jSONObject4.put("message", "Timer band kar diya ⏹️");
                                return jSONObject4;
                            } catch (Exception e) {
                                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Timer band nahi kar payi (", e.getMessage(), ")."), false);
                            }
                        }
                        z = false;
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), z);
                    case 915228724:
                        z = false;
                        if (!str3.equals("set_alarm")) {
                            return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), z);
                        }
                        int i3 = jSONObject2.getInt("hour");
                        int iOptInt = jSONObject2.optInt("minute", 0);
                        String strOptString = jSONObject2.optString("label");
                        if (i3 < 0 || i3 >= 24 || iOptInt < 0 || iOptInt >= 60) {
                            return AbstractC0094Ax.r("success", "message", "Time galat hai — hour 0-23 aur minute 0-59 hona chahiye.", false);
                        }
                        Intent intent2 = new Intent("android.intent.action.SET_ALARM");
                        intent2.putExtra("android.intent.extra.alarm.HOUR", i3);
                        intent2.putExtra("android.intent.extra.alarm.MINUTES", iOptInt);
                        intent2.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                        if (!AbstractC8011tn2.o(strOptString)) {
                            intent2.putExtra("android.intent.extra.alarm.MESSAGE", strOptString);
                        }
                        intent2.addFlags(268435456);
                        try {
                            context.startActivity(intent2);
                            try {
                                String str5 = "Alarm laga diya " + String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(iOptInt)}, 2)) + " baje" + (!AbstractC8011tn2.o(strOptString) ? " — \"" + strOptString + "\"" : "") + " ⏰" + (z(i3, strOptString, iOptInt) ? " Us time main bhi khud uth ke Boss ko awaaz de ke uthaungi — ye bhi bata do." : "");
                                jSONObjectR = new JSONObject();
                                jSONObjectR.put("success", true);
                                jSONObjectR.put("message", str5);
                            } catch (Exception e2) {
                                e = e2;
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Clock app nahi mili alarm set karne ke liye (", e.getMessage(), ")."), false);
                            }
                            break;
                        } catch (Exception e3) {
                            e = e3;
                        }
                        return jSONObjectR;
                    case 932697384:
                        if (str3.equals("set_timer")) {
                            double dOptDouble = jSONObject2.optDouble("minutes", Double.NaN);
                            String strOptString2 = jSONObject2.optString("label");
                            long jRound = (Double.isNaN(dOptDouble) || Double.isInfinite(dOptDouble) || dOptDouble <= 0.0d) ? 0L : Math.round(60.0d * dOptDouble);
                            if (jRound <= 0) {
                                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Timer ka time nahi mila (minutes '" + (Double.isNaN(dOptDouble) ? "" : Double.valueOf(dOptDouble)) + "'). Kitni der ka timer? minutes me bhejo, second ho to minute ka hissa (30 second = 0.5).", false);
                                if (!AbstractC8011tn2.o("needs_input")) {
                                    jSONObjectR2.put("_reason", "needs_input");
                                }
                            } else if (jRound > 86400) {
                                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Clock app 24 ghante se lamba timer nahi leti. Iske liye alarm lagao (set_alarm).", false);
                                if (!AbstractC8011tn2.o("needs_input")) {
                                    jSONObjectR2.put("_reason", "needs_input");
                                }
                            } else {
                                Intent intent3 = new Intent("android.intent.action.SET_TIMER");
                                intent3.putExtra("android.intent.extra.alarm.LENGTH", (int) jRound);
                                intent3.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                                if (!AbstractC8011tn2.o(strOptString2)) {
                                    intent3.putExtra("android.intent.extra.alarm.MESSAGE", strOptString2);
                                }
                                intent3.addFlags(268435456);
                                try {
                                    context.startActivity(intent3);
                                    String str6 = !AbstractC8011tn2.o(strOptString2) ? " — \"" + strOptString2 + "\"" : "";
                                    long j = 60;
                                    long j2 = jRound / j;
                                    long j3 = jRound % j;
                                    if (j2 == 0) {
                                        strF = AbstractC1329Mu.f(j3, " second");
                                    } else if (j3 == 0) {
                                        strF = AbstractC1329Mu.f(j2, " minute");
                                    } else {
                                        strF = j2 + " minute " + j3 + " second";
                                    }
                                    String str7 = strF + " ka timer chalu kar diya" + str6 + " ⏳";
                                    JSONObject jSONObject5 = new JSONObject();
                                    jSONObject5.put("success", true);
                                    jSONObject5.put("message", str7);
                                    jSONObjectR2 = jSONObject5;
                                } catch (Exception e4) {
                                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Clock app nahi mili timer set karne ke liye (", e4.getMessage(), ")."), false);
                                }
                            }
                            return jSONObjectR2;
                        }
                        z = false;
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), z);
                    default:
                        z = false;
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), z);
                }
            case 2:
                if (interfaceC4174fU instanceof C2201Ve) {
                    c2201Ve = (C2201Ve) interfaceC4174fU;
                    int i4 = c2201Ve.U;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c2201Ve.U = i4 - Integer.MIN_VALUE;
                    } else {
                        c2201Ve = new C2201Ve(this, interfaceC4174fU);
                    }
                } else {
                    c2201Ve = new C2201Ve(this, interfaceC4174fU);
                }
                Object objU = c2201Ve.S;
                XU xu2 = XU.O;
                int i5 = c2201Ve.U;
                if (i5 == 0) {
                    Gg3.i(objU);
                    if (!AbstractC2894ag3.b(str3, "install_apk")) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str3), false);
                    }
                    String strOptString3 = jSONObject2.optString("path");
                    if (AbstractC8011tn2.o(strOptString3)) {
                        strOptString3 = jSONObject2.optString("file");
                    }
                    C7191qj1 c7191qj1 = C7191qj1.b0;
                    c2201Ve.R = this;
                    c2201Ve.U = 1;
                    objU = c7191qj1.u(c2201Ve, this.b, strOptString3);
                    if (objU == xu2) {
                        return xu2;
                    }
                    c8516vg3 = this;
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8516vg3 = c2201Ve.R;
                    Gg3.i(objU);
                }
                InterfaceC5765lQ0 interfaceC5765lQ0 = (InterfaceC5765lQ0) objU;
                c8516vg3.getClass();
                if (interfaceC5765lQ0 instanceof C4695hQ0) {
                    C4695hQ0 c4695hQ0 = (C4695hQ0) interfaceC5765lQ0;
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", c4695hQ0.a.d, "' ka install screen khul gaya hai (phone pe dikh raha hai)", c4695hQ0.b ? " - ye version pehle se installed tha, to ye dobara install hoga" : "", ". User ko bolo: 'Install' dabao. Install ho gaya ya nahi, ye abhi pata nahi - user ke dabane ke baad `install_apk` dobara isi path se chalao, tabhi 'install ho gaya' bolna."), true);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                } else if (interfaceC5765lQ0 instanceof C4427gQ0) {
                    C4427gQ0 c4427gQ0 = (C4427gQ0) interfaceC5765lQ0;
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Maya app abhi saamne nahi hai, isliye install screen seedha nahi khul sakti. Phone ke notification me '", c4427gQ0.a.d, "' ke liye 'Install' aaya hai - user us pe tap kare, phir Install dabaye.", c4427gQ0.b ? " (Ye version pehle se installed hai.)" : "", " Install screen khul gayi, aisa mat bolna. Baad me `install_apk` dobara chalao to pata chalega install hua ya nahi."), true);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                } else if (interfaceC5765lQ0 instanceof C4159fQ0) {
                    String str8 = ((C4159fQ0) interfaceC5765lQ0).a.a;
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Install screen khuli hi nahi (phone ne rok di). Ye mat bolna ki khul gayi. User ko bolo: Files app -> Download -> ", AbstractC5868ln2.j0(str8, '/', str8), " pe tap karke Install dabao."), false);
                    if (!AbstractC8011tn2.o("blocked_by_os")) {
                        jSONObjectR3.put("_reason", "blocked_by_os");
                    }
                } else if (interfaceC5765lQ0 instanceof ZP0) {
                    String str9 = ((ZP0) interfaceC5765lQ0).a.a;
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Maya app abhi saamne nahi hai aur uski notifications band hain, isliye install screen nahi khul sakti - kuch nahi khula hai. User ko bolo: Maya app kholo, phir 'install screen kholo' bolo (ya Files app -> Download -> ", AbstractC5868ln2.j0(str9, '/', str9), " -> Install)."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                } else if (interfaceC5765lQ0 instanceof C3356cQ0) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", ((C3356cQ0) interfaceC5765lQ0).a ? "Maya ko 'install unknown apps' ki permission chahiye - uski settings screen khul gayi hai. User ko bolo: 'Allow from this source' on karo aur wapas aao. Phir `install_apk` dobara chalao." : "Maya ko 'install unknown apps' ki permission chahiye. User ko bolo: Maya app kholo (ya notification me Install pe tap karo, wahan Settings aayega) aur 'Allow from this source' on karo. Phir `install_apk` dobara chalao. Install screen abhi khuli nahi hai.", false);
                    if (!AbstractC8011tn2.o("needs_permission")) {
                        jSONObjectR3.put("_reason", "needs_permission");
                    }
                } else if (interfaceC5765lQ0 instanceof C3089bQ0) {
                    C1058Ke c1058Ke = ((C3089bQ0) interfaceC5765lQ0).a;
                    String str10 = c1058Ke.d;
                    StringBuilder sbB = AbstractC2868ab2.b("'", str10, "' phone me install ho gaya hai (version ");
                    sbB.append(c1058Ke.c);
                    sbB.append(", phone ne confirm kiya). User app drawer me '");
                    sbB.append(str10);
                    sbB.append("' khol sakta hai.");
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", sbB.toString(), true);
                } else if (interfaceC5765lQ0 instanceof C5229jQ0) {
                    C5229jQ0 c5229jQ0 = (C5229jQ0) interfaceC5765lQ0;
                    boolean z2 = c5229jQ0.b;
                    C1058Ke c1058Ke2 = c5229jQ0.a;
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(z2 ? AbstractC6079mb1.e("'", c1058Ke2.d, "' ka Install abhi notification me hai - user us pe tap kare, phir Install dabaye. ") : AbstractC6079mb1.e("Install screen abhi khuli hai, '", c1058Ke2.d, "' abhi install nahi hua. User wahan 'Install' dabaye. "), "Abhi install nahi hua hai; baad me `install_apk` dobara chalao."), true);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                } else if (interfaceC5765lQ0 instanceof YP0) {
                    YP0 yp0 = (YP0) interfaceC5765lQ0;
                    boolean z3 = yp0.b;
                    C1058Ke c1058Ke3 = yp0.a;
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(z3 ? AbstractC6079mb1.e("'", c1058Ke3.d, "' abhi install NAHI hua (notification wala Install nahi dabaya gaya). ") : AbstractC6079mb1.e("User install screen se wapas aa gaya aur '", c1058Ke3.d, "' install NAHI hua. "), "Poochho: install screen dobara kholun? Haan bole to `install_apk` dobara chalao."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                } else if (interfaceC5765lQ0 instanceof C3891eQ0) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye file phone pe nahi mili: ", ((C3891eQ0) interfaceC5765lQ0).a, ". Pehle APK sahi jagah copy karo (jaise `cp app/build/outputs/apk/debug/app-debug.apk /sdcard/Download/<naam>.apk`), phir dobara."), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR3.put("_reason", "not_found");
                    }
                } else if (interfaceC5765lQ0 instanceof C3624dQ0) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye APK file nahi hai (ya adhoori/kharab hai): ", ((C3624dQ0) interfaceC5765lQ0).a, ". Build dobara karke sahi .apk do."), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR3.put("_reason", "not_found");
                    }
                } else if (interfaceC5765lQ0 instanceof C4963iQ0) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Is jagah ki file install nahi kar sakti: ", ((C4963iQ0) interfaceC5765lQ0).a, ". APK /sdcard/Download me copy karo, phir uska path do."), false);
                } else if (interfaceC5765lQ0 instanceof C5497kQ0) {
                    C5497kQ0 c5497kQ0 = (C5497kQ0) interfaceC5765lQ0;
                    int iC = AbstractC0094Ax.C(c5497kQ0.b);
                    String str11 = c5497kQ0.a;
                    if (iC == 0) {
                        strE = AbstractC6079mb1.e("File padh nahi paayi: ", str11, ". User ko bolo: Files app -> Download -> file pe tap -> Install.");
                    } else if (iC == 1) {
                        strE = AbstractC6079mb1.e("Termux ne file share nahi ki (", str11, "). Termux me `allow-external-apps = true` hona chahiye (termux_status batayega), aur /sdcard ki file ke liye Termux ko storage permission (`termux-setup-storage`). Ye theek karke dobara chalao; tab tak raasta: Files app -> Download -> file pe tap -> Install.");
                    } else if (iC == 2) {
                        strE = "Ye APK bahut bada hai (300 MB se zyada) - yahan se install nahi hoga.";
                    } else if (iC == 3) {
                        strE = "Phone me jagah nahi hai, APK copy nahi ho paaya. Thodi jagah khali karke dobara.";
                    } else {
                        if (iC != 4) {
                            throw new C6288nN();
                        }
                        strE = "App me andar ki dikkat se install screen nahi khuli. User ko bolo: Files app -> Download -> file pe tap -> Install.";
                    }
                    String str12 = c5497kQ0.b != 2 ? "error" : "needs_permission";
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", strE, false);
                    if (!AbstractC8011tn2.o(str12)) {
                        jSONObjectR3.put("_reason", str12);
                    }
                } else {
                    if (!AbstractC2894ag3.b(interfaceC5765lQ0, C2821aQ0.a)) {
                        throw new C6288nN();
                    }
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Kaunsi APK? Path do, jaise /sdcard/Download/<naam>.apk.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                }
                return jSONObjectR3;
            case 3:
                return AbstractC5030if3.h(AbstractC5651l00.b, new C1305Mo(null, this, str3), interfaceC4174fU);
            case 4:
                if (interfaceC4174fU instanceof C1126Kv) {
                    c1126Kv = (C1126Kv) interfaceC4174fU;
                    int i6 = c1126Kv.V;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c1126Kv.V = i6 - Integer.MIN_VALUE;
                    } else {
                        c1126Kv = new C1126Kv(this, interfaceC4174fU);
                    }
                } else {
                    c1126Kv = new C1126Kv(this, interfaceC4174fU);
                }
                Object objH = c1126Kv.T;
                XU xu3 = XU.O;
                switch (c1126Kv.V) {
                    case 0:
                        Gg3.i(objH);
                        int iHashCode2 = str.hashCode();
                        Context context2 = this.b;
                        switch (iHashCode2) {
                            case -1006319693:
                                if (str3.equals("call_history")) {
                                    int iOptInt2 = jSONObject2.optInt("count", 5);
                                    String strOptString4 = jSONObject2.optString("type");
                                    c1126Kv.V = 5;
                                    objH = h(iOptInt2, c1126Kv, strOptString4);
                                    if (objH == xu3) {
                                        return xu3;
                                    }
                                    return objH;
                                }
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Unknown call action: ".concat(str3), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", "not_found");
                                return jSONObjectR4;
                            case -743290053:
                                if (str3.equals("block_number")) {
                                    String strOptString5 = jSONObject2.optString("number_or_name");
                                    if (AbstractC8011tn2.o(strOptString5)) {
                                        strOptString5 = jSONObject2.optString("number");
                                    }
                                    c1126Kv.V = 6;
                                    objH = f(strOptString5, c1126Kv);
                                    if (objH == xu3) {
                                        return xu3;
                                    }
                                    return objH;
                                }
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Unknown call action: ".concat(str3), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", "not_found");
                                return jSONObjectR4;
                            case -312010177:
                                if (str3.equals("answer_call")) {
                                    C4291fv c4291fv = C4291fv.a;
                                    String strD = UH0.d(UH0.a, 0L, 3);
                                    EnumC0714Gw enumC0714Gw = strD != null ? AbstractC0818Hw.a(strD).a : null;
                                    EnumC0714Gw enumC0714Gw2 = EnumC0714Gw.Q;
                                    if (enumC0714Gw == null || enumC0714Gw == enumC0714Gw2) {
                                        enumC0714Gw = jSONObject2.has("speaker") ? jSONObject2.optBoolean("speaker") ? EnumC0714Gw.O : EnumC0714Gw.P : enumC0714Gw2;
                                    }
                                    c1126Kv.R = this;
                                    c1126Kv.S = str3;
                                    c1126Kv.V = 1;
                                    objH = c4291fv.a(context2, enumC0714Gw, c1126Kv);
                                    if (objH == xu3) {
                                        return xu3;
                                    }
                                    c8516vg4 = this;
                                    c3488cv = (C3488cv) objH;
                                    if (!AbstractC8278un1.a.contains(str3) && !c3488cv.a && AbstractC2894ag3.b(c3488cv.c, "nothing_to_do")) {
                                        c1126Kv.R = null;
                                        c1126Kv.S = null;
                                        c1126Kv.V = 7;
                                        objH = c8516vg4.p(str3, c1126Kv);
                                        if (objH == xu3) {
                                            return xu3;
                                        }
                                        return objH;
                                    }
                                    jSONObjectJ = AbstractC7896tN0.j("success", c3488cv.a);
                                    jSONObjectJ.put("message", c3488cv.b);
                                    str2 = c3488cv.c;
                                    if (str2 != null || AbstractC8011tn2.o(str2)) {
                                        return jSONObjectJ;
                                    }
                                    jSONObjectJ.put("_reason", str2);
                                    return jSONObjectJ;
                                }
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Unknown call action: ".concat(str3), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", "not_found");
                                return jSONObjectR4;
                            case 353190686:
                                if (str3.equals("call_speaker")) {
                                    c1126Kv.V = 4;
                                    objH = i(jSONObject2, c1126Kv);
                                    if (objH == xu3) {
                                        return xu3;
                                    }
                                    return objH;
                                }
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Unknown call action: ".concat(str3), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", "not_found");
                                return jSONObjectR4;
                            case 1331833598:
                                if (str3.equals("reject_call")) {
                                    C4291fv c4291fv2 = C4291fv.a;
                                    c1126Kv.R = this;
                                    c1126Kv.S = str3;
                                    c1126Kv.V = 2;
                                    objH = c4291fv2.e(c1126Kv, context2, true);
                                    if (objH == xu3) {
                                        return xu3;
                                    }
                                    c8516vg4 = this;
                                    c3488cv = (C3488cv) objH;
                                    if (!AbstractC8278un1.a.contains(str3)) {
                                        break;
                                    }
                                    jSONObjectJ = AbstractC7896tN0.j("success", c3488cv.a);
                                    jSONObjectJ.put("message", c3488cv.b);
                                    str2 = c3488cv.c;
                                    if (str2 != null) {
                                        return jSONObjectJ;
                                    }
                                    return jSONObjectJ;
                                }
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Unknown call action: ".concat(str3), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", "not_found");
                                return jSONObjectR4;
                            case 1725037378:
                                if (str3.equals("end_call")) {
                                    C4291fv c4291fv3 = C4291fv.a;
                                    c1126Kv.R = this;
                                    c1126Kv.S = str3;
                                    c1126Kv.V = 3;
                                    objH = c4291fv3.e(c1126Kv, context2, false);
                                    if (objH == xu3) {
                                        return xu3;
                                    }
                                    c8516vg4 = this;
                                    c3488cv = (C3488cv) objH;
                                    if (!AbstractC8278un1.a.contains(str3)) {
                                        break;
                                    }
                                    jSONObjectJ = AbstractC7896tN0.j("success", c3488cv.a);
                                    jSONObjectJ.put("message", c3488cv.b);
                                    str2 = c3488cv.c;
                                    if (str2 != null) {
                                        return jSONObjectJ;
                                    }
                                    return jSONObjectJ;
                                }
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Unknown call action: ".concat(str3), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", "not_found");
                                return jSONObjectR4;
                            default:
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Unknown call action: ".concat(str3), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", "not_found");
                                return jSONObjectR4;
                        }
                    case 1:
                        str3 = c1126Kv.S;
                        c8516vg4 = c1126Kv.R;
                        Gg3.i(objH);
                        c3488cv = (C3488cv) objH;
                        if (!AbstractC8278un1.a.contains(str3)) {
                            break;
                        }
                        jSONObjectJ = AbstractC7896tN0.j("success", c3488cv.a);
                        jSONObjectJ.put("message", c3488cv.b);
                        str2 = c3488cv.c;
                        if (str2 != null) {
                            return jSONObjectJ;
                        }
                        return jSONObjectJ;
                    case 2:
                        str3 = c1126Kv.S;
                        c8516vg4 = c1126Kv.R;
                        Gg3.i(objH);
                        c3488cv = (C3488cv) objH;
                        if (!AbstractC8278un1.a.contains(str3)) {
                            break;
                        }
                        jSONObjectJ = AbstractC7896tN0.j("success", c3488cv.a);
                        jSONObjectJ.put("message", c3488cv.b);
                        str2 = c3488cv.c;
                        if (str2 != null) {
                            return jSONObjectJ;
                        }
                        return jSONObjectJ;
                    case 3:
                        str3 = c1126Kv.S;
                        c8516vg4 = c1126Kv.R;
                        Gg3.i(objH);
                        c3488cv = (C3488cv) objH;
                        if (!AbstractC8278un1.a.contains(str3)) {
                            break;
                        }
                        jSONObjectJ = AbstractC7896tN0.j("success", c3488cv.a);
                        jSONObjectJ.put("message", c3488cv.b);
                        str2 = c3488cv.c;
                        if (str2 != null) {
                            return jSONObjectJ;
                        }
                        return jSONObjectJ;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        Gg3.i(objH);
                        return objH;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            case 5:
                return AbstractC5030if3.h(AbstractC5651l00.b, new LS(str3, this, jSONObject2, null), interfaceC4174fU);
            case 6:
                if (!AbstractC2894ag3.b(str3, "set_driving_mode")) {
                    return AbstractC2894ag3.b(str3, "get_driving_mode") ? x(interfaceC4174fU) : AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str3), false);
                }
                Rg3 rg3 = C7273r30.c;
                Context context3 = this.b;
                C7273r30 c7273r30Z = rg3.z(context3);
                boolean zOptBoolean = jSONObject2.optBoolean("on", true);
                String strJ = AbstractC0094Ax.j("message", jSONObject2);
                if (strJ.length() > 0) {
                    c7273r30Z.c(strJ);
                }
                c7273r30Z.b(zOptBoolean);
                F53.c(context3);
                return zOptBoolean ? AbstractC0094Ax.r("success", "message", "Driving mode ON. Ab har incoming call apne aap kat jayega, caller ko SMS chala jayega, aur main bata dungi kiska call tha. Ye 1 ghante baad apne aap band ho jayega. Boss ko saaf bata do ki agle 1 ghante tak (ya jab tak wo band karne na bolein) koi call nahi aayega, aur zyada der chahiye to dobara on karna hoga.", true) : AbstractC0094Ax.r("success", "message", "Driving mode OFF. Ab calls normal aayenge.", true);
            case 7:
                if (!AbstractC2894ag3.b(str3, "listen_mode")) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str3), false);
                }
                String strOptString6 = jSONObject2.optString("mode");
                Integer num = null;
                if (jSONObject2.has("minutes")) {
                    Integer num2 = new Integer(jSONObject2.optInt("minutes", 0));
                    if (num2.intValue() > 0) {
                        num = num2;
                    }
                }
                return Kh3.d(this.b, strOptString6, num);
            case 8:
                return k(str, jSONObject, interfaceC4174fU);
            case 9:
                return l(str, jSONObject, interfaceC4174fU);
            default:
                int iHashCode3 = str.hashCode();
                if (iHashCode3 != -1650169417) {
                    if (iHashCode3 != 16780228) {
                        if (iHashCode3 == 1743636508 && str3.equals("get_current_time")) {
                            String string = AbstractC5868ln2.s0(jSONObject2.optString("timezone", "")).toString();
                            TimeZone timeZone = string.length() == 0 ? TimeZone.getDefault() : TimeZone.getTimeZone(string);
                            if (string.length() > 0 && AbstractC2894ag3.b(timeZone.getID(), "GMT") && !string.equalsIgnoreCase("GMT") && !string.equalsIgnoreCase("UTC")) {
                                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", string, "' timezone samajh nahi aaya — sahi naam do (jaise 'Asia/Kolkata')."), false);
                            }
                            Date date = new Date();
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm a", Locale.getDefault());
                            simpleDateFormat.setTimeZone(timeZone);
                            String str13 = simpleDateFormat.format(date);
                            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                            simpleDateFormat2.setTimeZone(timeZone);
                            String str14 = simpleDateFormat2.format(date);
                            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault());
                            simpleDateFormat3.setTimeZone(timeZone);
                            String str15 = simpleDateFormat3.format(date);
                            String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(date), 0);
                            String strE2 = string.length() != 0 ? AbstractC6079mb1.e(" (", string, ")") : "";
                            int offset = timeZone.getOffset(date.getTime());
                            char c = offset < 0 ? '-' : '+';
                            int iAbs = Math.abs(offset) / 60000;
                            String str16 = String.format(Locale.ENGLISH, "UTC" + c + "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iAbs / 60), Integer.valueOf(iAbs % 60)}, 2));
                            String strE3 = string.length() == 0 ? "Ye phone ki local ghadi se live liya hai (UTC nahi)" : AbstractC6079mb1.e("Ye ", string, " ka time hai");
                            StringBuilder sbN = AbstractC0094Ax.n("EXACT abhi ka time", strE2, ": ", str13, " — ");
                            AbstractC0707Gu0.p(sbN, str15, ". [24h: ", str14, ", ");
                            AbstractC0707Gu0.p(sbN, displayName, ", ", str16, "]. ");
                            return AbstractC0094Ax.r("success", "message", NK.h(sbN, strE3, "; system prompt wala time purana ho chuka hai. Bolte waqt sirf ghanta-minute naturally bolo, seconds mat bolo."), true);
                        }
                    } else if (str3.equals("show_alarms")) {
                        return u(interfaceC4174fU);
                    }
                } else if (str3.equals("add_calendar_event")) {
                    String string2 = jSONObject2.getString("title");
                    int iOptInt3 = jSONObject2.optInt("start_in_minutes", 60);
                    int iOptInt4 = jSONObject2.optInt("duration_minutes", 60);
                    String strOptString7 = jSONObject2.optString("description", "");
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(12, iOptInt3);
                    long timeInMillis = calendar.getTimeInMillis();
                    if (iOptInt4 < 1) {
                        iOptInt4 = 1;
                    }
                    Intent intent4 = new Intent("android.intent.action.INSERT");
                    intent4.setData(CalendarContract.Events.CONTENT_URI);
                    intent4.putExtra("title", string2);
                    intent4.putExtra("beginTime", timeInMillis);
                    intent4.putExtra("endTime", (((long) iOptInt4) * 60000) + timeInMillis);
                    if (!AbstractC8011tn2.o(strOptString7)) {
                        intent4.putExtra("description", strOptString7);
                    }
                    intent4.addFlags(268435456);
                    return w(intent4, "Calendar ka form khul gaya - '" + string2 + "' abhi bana NAHI hai: user Save dabayega tab event banega. User ko yahi bolo; 'bana diya' ya 'add kar diya' mat bolna.");
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), false);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        switch (this.a) {
            case 0:
                List list = this.c;
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(C7854tC2.a((String) it.next()));
                }
                return arrayList;
            case 1:
                return AbstractC6820pM.i(C7854tC2.a("set_alarm"), C7854tC2.a("set_timer"), C7854tC2.a("cancel_alarm"), C7854tC2.a("cancel_timer"));
            case 2:
                return Collections.singletonList(C7854tC2.a("install_apk"));
            case 3:
                return AbstractC6820pM.i(C7854tC2.a("export_backup"), C7854tC2.a("backup_status"));
            case 4:
                return AbstractC6820pM.i(C7854tC2.a("answer_call"), C7854tC2.a("reject_call"), C7854tC2.a("end_call"), C7854tC2.a("call_speaker"), C7854tC2.a("call_history"), C7854tC2.a("block_number"));
            case 5:
                return AbstractC6820pM.i(C7854tC2.a("save_contact"), C7854tC2.a("edit_contact"));
            case 6:
                return AbstractC6820pM.i(C7854tC2.a("set_driving_mode"), C7854tC2.a("get_driving_mode"));
            case 7:
                return Collections.singletonList(C7854tC2.a("listen_mode"));
            case 8:
                return Collections.singletonList(C7854tC2.a("get_now_playing"));
            case 9:
                return AbstractC6820pM.i(C7854tC2.a("spotify_play"), C7854tC2.a("recent_songs"));
            default:
                return AbstractC6820pM.i(C7854tC2.a("get_current_time"), C7854tC2.a("show_alarms"), C7854tC2.a("add_calendar_event"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(AudioManager audioManager, boolean z, long j, InterfaceC4174fU interfaceC4174fU) {
        C0398Dv c0398Dv;
        long jElapsedRealtime;
        C8516vg2 c8516vg2;
        if (interfaceC4174fU instanceof C0398Dv) {
            c0398Dv = (C0398Dv) interfaceC4174fU;
            int i = c0398Dv.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0398Dv.X = i - Integer.MIN_VALUE;
            } else {
                c0398Dv = new C0398Dv(this, interfaceC4174fU);
            }
        } else {
            c0398Dv = new C0398Dv(this, interfaceC4174fU);
        }
        Object obj = c0398Dv.V;
        XU xu = XU.O;
        int i2 = c0398Dv.X;
        if (i2 == 0) {
            Gg3.i(obj);
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
            c8516vg2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c0398Dv.U;
            boolean z2 = c0398Dv.T;
            AudioManager audioManager2 = c0398Dv.S;
            c8516vg2 = c0398Dv.R;
            Gg3.i(obj);
            jElapsedRealtime = j2;
            z = z2;
            audioManager = audioManager2;
        }
        do {
            c8516vg2.getClass();
            if (q(audioManager) == z) {
                return Boolean.TRUE;
            }
            if (SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                return Boolean.FALSE;
            }
            c0398Dv.R = c8516vg2;
            c0398Dv.S = audioManager;
            c0398Dv.T = z;
            c0398Dv.U = jElapsedRealtime;
            c0398Dv.X = 1;
        } while (R03.b(150L, c0398Dv) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0119 A[Catch: all -> 0x011c, TryCatch #1 {all -> 0x011c, blocks: (B:58:0x010c, B:60:0x0119, B:65:0x0121), top: B:101:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:63:0x011e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0121 A[Catch: all -> 0x011c, TRY_LEAVE, TryCatch #1 {all -> 0x011c, blocks: (B:58:0x010c, B:60:0x0119, B:65:0x0121), top: B:101:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0154  */
    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    /* JADX WARN: Code duplicated, block: B:85:0x015f  */
    /* JADX WARN: Code duplicated, block: B:89:0x016a  */
    /* JADX WARN: Code duplicated, block: B:91:0x016e  */
    /* JADX WARN: Code duplicated, block: B:93:0x017b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0190  */
    /* JADX WARN: Code duplicated, block: B:99:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public Object f(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0502Ev c0502Ev;
        C8516vg2 c8516vg2;
        String str2;
        C8516vg2 c8516vg3;
        String str3;
        Object nu1;
        Intent intent;
        Object nu2;
        Object obj;
        boolean z;
        String strConcat;
        JSONObject jSONObjectR;
        Object systemService;
        TelecomManager telecomManager;
        if (interfaceC4174fU instanceof C0502Ev) {
            c0502Ev = (C0502Ev) interfaceC4174fU;
            int i = c0502Ev.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0502Ev.V = i - Integer.MIN_VALUE;
            } else {
                c0502Ev = new C0502Ev(this, interfaceC4174fU);
            }
        } else {
            c0502Ev = new C0502Ev(this, interfaceC4174fU);
        }
        Object obj2 = c0502Ev.T;
        XU xu = XU.O;
        int i2 = c0502Ev.V;
        try {
            if (i2 == 0) {
                Gg3.i(obj2);
                String string = AbstractC5868ln2.s0(str).toString();
                if (string.length() > 0) {
                    String string2 = AbstractC5868ln2.s0(string).toString();
                    if (string2.length() != 0) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < string2.length()) {
                                char cCharAt = string2.charAt(i3);
                                if (Character.isDigit(cCharAt) || AbstractC5868ln2.y("+ -()", cCharAt)) {
                                    i3++;
                                }
                            } else {
                                int i4 = 0;
                                for (int i5 = 0; i5 < string2.length(); i5++) {
                                    if (Character.isDigit(string2.charAt(i5))) {
                                        i4++;
                                    }
                                }
                                if (3 <= i4 && i4 < 16) {
                                    str3 = string;
                                    c8516vg2 = this;
                                }
                            }
                        }
                    }
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    C0606Fv c0606Fv = new C0606Fv(null, this, string);
                    c0502Ev.R = this;
                    c0502Ev.S = string;
                    c0502Ev.V = 1;
                    Object objH = AbstractC5030if3.h(executorC8203uX, c0606Fv, c0502Ev);
                    if (objH == xu) {
                        return xu;
                    }
                    str2 = string;
                    obj2 = objH;
                    c8516vg3 = this;
                } else {
                    c8516vg2 = this;
                    str3 = null;
                }
                if (str3 != null) {
                    try {
                        ((ClipboardManager) c8516vg2.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya", str3));
                    } catch (Throwable unused) {
                    }
                }
                systemService = c8516vg2.b.getSystemService("telecom");
                if (systemService instanceof TelecomManager) {
                    telecomManager = (TelecomManager) systemService;
                } else {
                    telecomManager = null;
                }
                if (telecomManager != null) {
                    nu1 = telecomManager.createManageBlockedNumbersIntent();
                } else {
                    nu1 = null;
                }
                intent = (Intent) (nu1 instanceof NU1 ? null : nu1);
                if (intent != null) {
                    try {
                        c8516vg2.b.startActivity(intent.addFlags(268435456));
                        nu2 = Boolean.TRUE;
                    } catch (Throwable th) {
                        nu2 = new NU1(th);
                    }
                    obj = Boolean.FALSE;
                    if (nu2 instanceof NU1) {
                        nu2 = obj;
                    }
                    if (((Boolean) nu2).booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (str3 != null || (strConcat = str3.concat(" (clipboard pe copy kar diya hai, wahan paste kar do)")) == null) {
                    strConcat = "number";
                }
                if (z) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Blocked numbers screen khol di. Android sirf phone ke dialer ko number block karne deta hai, isliye wahan 'Add a number' dabake ", strConcat, " daalo - tabhi block hoga. Maine abhi block NAHI kiya, isliye 'block ho gaya' mat bolna."), true);
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Is phone pe Blocked numbers screen seedhe nahi khul payi. User Phone app > Settings > Blocked numbers me jaake ", strConcat, " add kar le. Maine block NAHI kiya."), false);
                if (!AbstractC8011tn2.o("blocked_by_os")) {
                    jSONObjectR.put("_reason", "blocked_by_os");
                }
                return jSONObjectR;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c0502Ev.S;
            c8516vg3 = c0502Ev.R;
            Gg3.i(obj2);
            systemService = c8516vg2.b.getSystemService("telecom");
            if (systemService instanceof TelecomManager) {
                telecomManager = (TelecomManager) systemService;
            } else {
                telecomManager = null;
            }
            if (telecomManager != null) {
                nu1 = telecomManager.createManageBlockedNumbersIntent();
            } else {
                nu1 = null;
            }
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        KS ks = (KS) obj2;
        if (ks instanceof HS) {
            c8516vg2 = c8516vg3;
            str3 = ((HS) ks).a.b;
        } else {
            if (ks instanceof GS) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str2, "' se ek se zyada contact milte hain: ", AbstractC6552oM.Q(((GS) ks).a, "; ", null, null, C9616zn.f0, 30), ". User se pucho kaunsa block karna hai."), false);
                if (!AbstractC8011tn2.o("ambiguous")) {
                    jSONObjectR2.put("_reason", "ambiguous");
                }
                return jSONObjectR2;
            }
            c8516vg2 = c8516vg3;
            str3 = null;
        }
        if (str3 != null) {
            ((ClipboardManager) c8516vg2.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya", str3));
        }
        intent = (Intent) (nu1 instanceof NU1 ? null : nu1);
        if (intent != null) {
            c8516vg2.b.startActivity(intent.addFlags(268435456));
            nu2 = Boolean.TRUE;
            obj = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj;
            }
            if (((Boolean) nu2).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (str3 != null) {
            strConcat = "number";
        } else {
            strConcat = "number";
        }
        if (z) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Blocked numbers screen khol di. Android sirf phone ke dialer ko number block karne deta hai, isliye wahan 'Add a number' dabake ", strConcat, " daalo - tabhi block hoga. Maine abhi block NAHI kiya, isliye 'block ho gaya' mat bolna."), true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Is phone pe Blocked numbers screen seedhe nahi khul payi. User Phone app > Settings > Blocked numbers me jaake ", strConcat, " add kar le. Maine block NAHI kiya."), false);
        if (!AbstractC8011tn2.o("blocked_by_os")) {
            jSONObjectR.put("_reason", "blocked_by_os");
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object h(int i, InterfaceC4174fU interfaceC4174fU, String str) throws JSONException {
        C0710Gv c0710Gv;
        EnumC6169mw enumC6169mw;
        EnumC6169mw enumC6169mw2;
        String string;
        if (interfaceC4174fU instanceof C0710Gv) {
            c0710Gv = (C0710Gv) interfaceC4174fU;
            int i2 = c0710Gv.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0710Gv.U = i2 - Integer.MIN_VALUE;
            } else {
                c0710Gv = new C0710Gv(this, interfaceC4174fU);
            }
        } else {
            c0710Gv = new C0710Gv(this, interfaceC4174fU);
        }
        Object objH = c0710Gv.S;
        XU xu = XU.O;
        int i3 = c0710Gv.U;
        EnumC6169mw enumC6169mw3 = EnumC6169mw.O;
        if (i3 == 0) {
            Gg3.i(objH);
            if (AbstractC4986iW.d(this.b, "android.permission.READ_CALL_LOG") != 0) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Call history padhne ki permission (Call logs) OFF hai - Maya ki Permissions screen se 'Call logs' allow karo, phir dobara bolo.", false);
                if (!AbstractC8011tn2.o("needs_permission")) {
                    jSONObjectR.put("_reason", "needs_permission");
                }
                return jSONObjectR;
            }
            int i4 = AbstractC9316yf3.i(i, 1, 20);
            String lowerCase = (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
            if (lowerCase == null) {
                lowerCase = "";
            }
            switch (lowerCase) {
                case "missed calls":
                    enumC6169mw = EnumC6169mw.P;
                    break;
                case "dialed":
                    enumC6169mw = EnumC6169mw.R;
                    break;
                case "missed":
                    enumC6169mw = EnumC6169mw.P;
                    break;
                case "received":
                case "in":
                    enumC6169mw = EnumC6169mw.Q;
                    break;
                case "out":
                    enumC6169mw = EnumC6169mw.R;
                    break;
                case "miss":
                    enumC6169mw = EnumC6169mw.P;
                    break;
                case "outgoing":
                    enumC6169mw = EnumC6169mw.R;
                    break;
                case "incoming":
                    enumC6169mw = EnumC6169mw.Q;
                    break;
                case "dialled":
                    enumC6169mw = EnumC6169mw.R;
                    break;
                default:
                    enumC6169mw = enumC6169mw3;
                    break;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C0918Iv c0918Iv = new C0918Iv(this, i4, enumC6169mw, null);
            c0710Gv.R = enumC6169mw;
            c0710Gv.U = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c0918Iv, c0710Gv);
            if (objH == xu) {
                return xu;
            }
            enumC6169mw2 = enumC6169mw;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC6169mw2 = c0710Gv.R;
            Gg3.i(objH);
        }
        List list = (List) objH;
        if (list == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Call history padh nahi payi.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR2.put("_reason", "error");
            }
            return jSONObjectR2;
        }
        if (!list.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.c(list.size(), "Pichhli ", " calls (nayi pehle):\n", AbstractC6552oM.Q(list, "\n", null, null, new C0814Hv(System.currentTimeMillis(), ZoneId.systemDefault(), 0), 30)), true);
        }
        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", enumC6169mw2 == enumC6169mw3 ? "Call history khaali hai." : "Is tarah ki koi call history me nahi mili.", true);
        if (!AbstractC8011tn2.o("nothing_to_do")) {
            jSONObjectR3.put("_reason", "nothing_to_do");
        }
        return jSONObjectR3;
    }

    /* JADX WARN: Code duplicated, block: B:184:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:188:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:194:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:198:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0131  */
    /* JADX WARN: Code duplicated, block: B:73:0x0137  */
    /* JADX WARN: Code duplicated, block: B:87:0x0166  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x016d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    /* JADX WARN: Code duplicated, block: B:97:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0181  */
    public Object i(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1022Jv c1022Jv;
        int i;
        boolean z;
        Object nu1;
        Boolean boolValueOf;
        boolean z2;
        boolean z3;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        boolean z4 = false;
        if (interfaceC4174fU instanceof C1022Jv) {
            c1022Jv = (C1022Jv) interfaceC4174fU;
            int i2 = c1022Jv.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1022Jv.T = i2 - Integer.MIN_VALUE;
            } else {
                c1022Jv = new C1022Jv(this, interfaceC4174fU);
            }
        } else {
            c1022Jv = new C1022Jv(this, interfaceC4174fU);
        }
        C1022Jv c1022Jv2 = c1022Jv;
        Object objA = c1022Jv2.R;
        Object obj = XU.O;
        int i3 = c1022Jv2.T;
        if (i3 != 0) {
            if (i3 == 1) {
                Gg3.i(objA);
                if (((Boolean) objA).booleanValue()) {
                    return AbstractC0094Ax.r("success", "message", "Call speaker pe daal di.", true);
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Speaker on karne ki koshish ki, par phone ne confirm nahi kiya ki speaker on hua. User call screen pe Speaker button dabaa de.", false);
                if (AbstractC8011tn2.o("blocked_by_os")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "blocked_by_os");
                return jSONObjectR;
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
            if (((Boolean) objA).booleanValue()) {
                return AbstractC0094Ax.r("success", "message", "Speaker band kar diya - call ab earpiece pe hai.", true);
            }
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Speaker band nahi ho paya - phone ne maana nahi. User call screen pe Speaker button dabaa de.", false);
            if (AbstractC8011tn2.o("blocked_by_os")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "blocked_by_os");
            return jSONObjectR2;
        }
        Gg3.i(objA);
        String strD = UH0.d(UH0.a, 0L, 3);
        EnumC0714Gw enumC0714Gw = strD != null ? AbstractC0818Hw.a(strD).a : null;
        Boolean boolValueOf2 = jSONObject.has("on") ? Boolean.valueOf(jSONObject.optBoolean("on")) : null;
        Set set = AbstractC0353Dj2.a;
        String string = strD != null ? AbstractC5868ln2.s0(strD).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            int i4 = enumC0714Gw == null ? -1 : AbstractC0249Cj2.a[enumC0714Gw.ordinal()];
            if (i4 == 1) {
                i = 1;
            } else if (i4 != 2) {
                List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(string)), new char[]{' '}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listD0) {
                    if (((String) obj2).length() > 0) {
                        arrayList.add(obj2);
                    }
                }
                Set setT0 = AbstractC6552oM.t0(arrayList);
                boolean z5 = setT0 instanceof Collection;
                if (!z5 || !setT0.isEmpty()) {
                    Iterator it = setT0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z4 = false;
                            break;
                        }
                        if (AbstractC0353Dj2.a.contains((String) it.next())) {
                            z4 = true;
                            break;
                        }
                    }
                }
                if (!z5 || !setT0.isEmpty()) {
                    Iterator it2 = setT0.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (AbstractC0353Dj2.b.contains((String) it2.next())) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                    break;
                }
                if (z4 && !z2) {
                    i = 1;
                } else if (!z2 || z4) {
                    if (!z5 || !setT0.isEmpty()) {
                        Iterator it3 = setT0.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (AbstractC0353Dj2.c.contains((String) it3.next())) {
                                }
                            } else if (BX2.b(arrayList)) {
                                z3 = false;
                            }
                            z3 = true;
                        }
                    } else if (BX2.b(arrayList)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!z4 && !z3) {
                        i = 3;
                    } else if (AbstractC2894ag3.b(boolValueOf2, Boolean.TRUE)) {
                        i = 1;
                    } else if (AbstractC2894ag3.b(boolValueOf2, Boolean.FALSE)) {
                        i = 2;
                    } else {
                        if (boolValueOf2 == null) {
                            throw new C6288nN();
                        }
                        i = 4;
                    }
                } else {
                    i = 2;
                }
            } else {
                i = 2;
            }
        } else if (AbstractC2894ag3.b(boolValueOf2, Boolean.TRUE)) {
            i = 1;
        } else if (AbstractC2894ag3.b(boolValueOf2, Boolean.FALSE)) {
            i = 2;
        } else {
            if (boolValueOf2 == null) {
                throw new C6288nN();
            }
            i = 4;
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            z = true;
        } else {
            if (iC != 1) {
                if (iC == 2) {
                    JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "User ki baat me speaker ka zikr nahi tha, isliye call ka speaker nahi chheda. (Galti se chala ho to is par kuch mat bolo.)", false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR3.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR3;
                }
                if (iC != 3) {
                    throw new C6288nN();
                }
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Speaker on karna hai ya band? 'on' true/false bhejo.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR4.put("_reason", "needs_input");
                }
                return jSONObjectR4;
            }
            z = false;
        }
        Context context = this.b;
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager == null) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Audio service nahi mili.", false);
            if (!AbstractC8011tn2.o("blocked_by_os")) {
                jSONObjectR5.put("_reason", "blocked_by_os");
            }
            return jSONObjectR5;
        }
        try {
            nu1 = new Integer(audioManager.getMode());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object num = new Integer(-1);
        if (nu1 instanceof NU1) {
            nu1 = num;
        }
        int iIntValue = ((Number) nu1).intValue();
        C4291fv c4291fv = C4291fv.a;
        Integer numF = C4291fv.f(context);
        if (numF != null) {
            boolValueOf = Boolean.valueOf(numF.intValue() == 2);
        } else {
            boolValueOf = (iIntValue == 0 || iIntValue == 1) ? Boolean.FALSE : iIntValue != 2 ? null : Boolean.TRUE;
        }
        if (!AbstractC2894ag3.b(boolValueOf, Boolean.TRUE)) {
            if (AbstractC2894ag3.b(boolValueOf, Boolean.FALSE)) {
                JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Abhi koi phone call chal nahi rahi, isliye speaker kuch nahi badla.", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR6.put("_reason", "nothing_to_do");
                }
                return jSONObjectR6;
            }
            if (boolValueOf == null) {
                JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Phone ye nahi bata raha ki call chal rahi hai ya nahi ('Phone' permission off ho sakti hai), isliye speaker nahi chheda. User call screen pe Speaker button dabaa de.", false);
                if (!AbstractC8011tn2.o("needs_permission")) {
                    jSONObjectR7.put("_reason", "needs_permission");
                }
                return jSONObjectR7;
            }
        }
        if (q(audioManager) == z) {
            JSONObject jSONObjectR8 = AbstractC0094Ax.r("success", "message", z ? "Call pehle se speaker pe hai." : "Call pehle se earpiece pe hai, speaker band hai.", true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR8.put("_reason", "nothing_to_do");
            }
            return jSONObjectR8;
        }
        if (!z) {
            c1022Jv2.T = 2;
            objA = A(audioManager, c1022Jv2);
            if (objA == obj) {
                return obj;
            }
            if (((Boolean) objA).booleanValue()) {
                return AbstractC0094Ax.r("success", "message", "Speaker band kar diya - call ab earpiece pe hai.", true);
            }
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Speaker band nahi ho paya - phone ne maana nahi. User call screen pe Speaker button dabaa de.", false);
            if (AbstractC8011tn2.o("blocked_by_os")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "blocked_by_os");
            return jSONObjectR2;
        }
        C0402Dw c0402Dw = C0402Dw.a;
        C0402Dw.a(context, EnumC0714Gw.O);
        c1022Jv2.T = 1;
        objA = e(audioManager, true, 9000L, c1022Jv2);
        if (objA == obj) {
            return obj;
        }
        if (((Boolean) objA).booleanValue()) {
            return AbstractC0094Ax.r("success", "message", "Call speaker pe daal di.", true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Speaker on karne ki koshish ki, par phone ne confirm nahi kiya ki speaker on hua. User call screen pe Speaker button dabaa de.", false);
        if (AbstractC8011tn2.o("blocked_by_os")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "blocked_by_os");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02db  */
    /* JADX WARN: Code duplicated, block: B:137:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x011c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x013a -> B:46:0x013c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object j(java.lang.Integer r24, int r25, java.lang.String r26, boolean r27, defpackage.InterfaceC4174fU r28) {
        /*
            Method dump skipped, instruction units count: 941
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8516vg2.j(java.lang.Integer, int, java.lang.String, boolean, fU):java.lang.Object");
    }

    public JSONObject m(Intent intent, String str) {
        try {
            this.b.startActivity(intent);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", str);
            return jSONObject;
        } catch (Exception e) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Contacts app nahi khul paya: ", e.getMessage()), false);
        }
    }

    public Long n() {
        Object nu1;
        AlarmManager.AlarmClockInfo nextAlarmClock;
        try {
            Object systemService = this.b.getSystemService("alarm");
            AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
            nu1 = (alarmManager == null || (nextAlarmClock = alarmManager.getNextAlarmClock()) == null) ? null : Long.valueOf(nextAlarmClock.getTriggerTime());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (Long) (nu1 instanceof NU1 ? null : nu1);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0098 -> B:25:0x0099). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object p(java.lang.String r26, defpackage.InterfaceC4174fU r27) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8516vg2.p(java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable r(InterfaceC4174fU interfaceC4174fU) {
        C7809t30 c7809t30;
        Serializable nu1;
        if (interfaceC4174fU instanceof C7809t30) {
            c7809t30 = (C7809t30) interfaceC4174fU;
            int i = c7809t30.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7809t30.T = i - Integer.MIN_VALUE;
            } else {
                c7809t30 = new C7809t30(this, interfaceC4174fU);
            }
        } else {
            c7809t30 = new C7809t30(this, interfaceC4174fU);
        }
        Object objD = c7809t30.R;
        XU xu = XU.O;
        int i2 = c7809t30.T;
        try {
            if (i2 == 0) {
                Gg3.i(objD);
                S72 s72D = S72.g.d(this.b);
                c7809t30.T = 1;
                objD = AbstractC7301r83.d(s72D.f, c7809t30);
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objD);
            }
            nu1 = ((C4205fb1) objD).h;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? "" : nu1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object s(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7444rg2 c7444rg2;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        if (interfaceC4174fU instanceof C7444rg2) {
            c7444rg2 = (C7444rg2) interfaceC4174fU;
            int i = c7444rg2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7444rg2.T = i - Integer.MIN_VALUE;
            } else {
                c7444rg2 = new C7444rg2(this, interfaceC4174fU);
            }
        } else {
            c7444rg2 = new C7444rg2(this, interfaceC4174fU);
        }
        Object objJ = c7444rg2.R;
        XU xu = XU.O;
        int i2 = c7444rg2.T;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(objJ);
                if (((SF1) objJ) instanceof QF1) {
                    return AbstractC0094Ax.r("success", "message", "Boss ne dost wali game chhod di (haar maani). Dost jeet gaye.", true);
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Game chhodne ka request nahi gaya. Boss screen pe 'Chhod do' dabayein.", false);
                if (AbstractC8011tn2.o("unreachable")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "unreachable");
                return jSONObjectR;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objJ);
            if (((Boolean) objJ).booleanValue()) {
                return AbstractC0094Ax.r("success", "message", "Game band kar di (koi jeeta-haara nahi gina). Nayi ke liye snakes_start.", true);
            }
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Koi saanp-seedhi chal hi nahi rahi.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "nothing_to_do");
            return jSONObjectR2;
        }
        Gg3.i(objJ);
        C1169Lf2 c1169Lf2 = C1169Lf2.a;
        if (C1169Lf2.b()) {
            c7444rg2.T = 1;
            objJ = C1169Lf2.i("room.resign", c7444rg2);
            if (objJ == xu) {
                return xu;
            }
            if (((SF1) objJ) instanceof QF1) {
                return AbstractC0094Ax.r("success", "message", "Boss ne dost wali game chhod di (haar maani). Dost jeet gaye.", true);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Game chhodne ka request nahi gaya. Boss screen pe 'Chhod do' dabayein.", false);
            if (AbstractC8011tn2.o("unreachable")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "unreachable");
            return jSONObjectR;
        }
        C8511vf2 c8511vf2 = C8511vf2.a;
        c7444rg2.T = 2;
        objJ = c8511vf2.j(c7444rg2);
        if (objJ == xu) {
            return xu;
        }
        if (((Boolean) objJ).booleanValue()) {
            return AbstractC0094Ax.r("success", "message", "Game band kar di (koi jeeta-haara nahi gina). Nayi ke liye snakes_start.", true);
        }
        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Koi saanp-seedhi chal hi nahi rahi.", false);
        if (AbstractC8011tn2.o("nothing_to_do")) {
            return jSONObjectR2;
        }
        jSONObjectR2.put("_reason", "nothing_to_do");
        return jSONObjectR2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object t(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7712sg2 c7712sg2;
        C8516vg2 c8516vg2;
        AbstractC4226ff2 abstractC4226ff2;
        Object objC;
        C8516vg2 c8516vg3;
        AbstractC4226ff2 abstractC4226ff3;
        String strJ;
        if (interfaceC4174fU instanceof C7712sg2) {
            c7712sg2 = (C7712sg2) interfaceC4174fU;
            int i = c7712sg2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7712sg2.V = i - Integer.MIN_VALUE;
            } else {
                c7712sg2 = new C7712sg2(this, interfaceC4174fU);
            }
        } else {
            c7712sg2 = new C7712sg2(this, interfaceC4174fU);
        }
        Object objK = c7712sg2.T;
        XU xu = XU.O;
        int i2 = c7712sg2.V;
        C6909pg2 c6909pg2 = d;
        if (i2 == 0) {
            Gg3.i(objK);
            boolean zOptBoolean = jSONObject.optBoolean("by_maya", false);
            C1169Lf2 c1169Lf2 = C1169Lf2.a;
            if (C1169Lf2.b()) {
                c7712sg2.V = 1;
                objK = c6909pg2.b(zOptBoolean, c7712sg2);
                return objK == xu ? xu : objK;
            }
            C8511vf2 c8511vf2 = C8511vf2.a;
            EnumC4762hf2 enumC4762hf2 = EnumC4762hf2.P;
            c7712sg2.R = this;
            c7712sg2.V = 2;
            objK = c8511vf2.k(enumC4762hf2, zOptBoolean, c7712sg2);
            if (objK == xu) {
                return xu;
            }
            c8516vg2 = this;
            abstractC4226ff2 = (AbstractC4226ff2) objK;
            Context context = c8516vg2.b;
            c7712sg2.R = c8516vg2;
            c7712sg2.S = abstractC4226ff2;
            c7712sg2.V = 3;
            objC = d.c(c7712sg2, context, "snakes");
            if (objC == xu) {
                return xu;
            }
            c8516vg3 = c8516vg2;
            abstractC4226ff3 = abstractC4226ff2;
            objK = objC;
        } else {
            if (i2 == 1) {
                Gg3.i(objK);
            }
            if (i2 == 2) {
                c8516vg2 = c7712sg2.R;
                Gg3.i(objK);
                abstractC4226ff2 = (AbstractC4226ff2) objK;
                Context context2 = c8516vg2.b;
                c7712sg2.R = c8516vg2;
                c7712sg2.S = abstractC4226ff2;
                c7712sg2.V = 3;
                objC = d.c(c7712sg2, context2, "snakes");
                if (objC == xu) {
                    return xu;
                }
                c8516vg3 = c8516vg2;
                abstractC4226ff3 = abstractC4226ff2;
                objK = objC;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                abstractC4226ff3 = c7712sg2.S;
                c8516vg3 = c7712sg2.R;
                Gg3.i(objK);
            }
        }
        boolean zBooleanValue = ((Boolean) objK).booleanValue();
        if (abstractC4226ff3 instanceof C3958ef2) {
            int iC = AbstractC0094Ax.C(((C3958ef2) abstractC4226ff3).a);
            if (iC == 0) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi saanp-seedhi nahi chal rahi. snakes_start se shuru karo (Boss se poochho kitne khiladi).", false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "nothing_to_do");
                return jSONObjectR;
            }
            if (iC != 1) {
                if (iC != 2) {
                    throw new C6288nN();
                }
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Game khatam ho chuki. Nayi ke liye snakes_start. Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.", false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "nothing_to_do");
                return jSONObjectR2;
            }
            C8511vf2 c8511vf3 = C8511vf2.a;
            C4499gg2 c4499gg2 = ((C4494gf2) C8511vf2.e.O.getValue()).c;
            if (c4499gg2 == null || c4499gg2.b()) {
                strJ = "tumhari goti ki";
            } else {
                List list = AbstractC9320yg2.a;
                strJ = AbstractC3708dj.j(AbstractC9320yg2.m(c4499gg2.c, C8511vf2.l(c4499gg2.a)), " ki");
            }
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi Boss ki baari nahi - abhi ", strJ, " baari hai. snakes_roll dobara MAT karo: Boss ki baari aate hi bataya jayega. Boss ko bas ek chhoti line me bata do kiski baari hai."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR3.put("_reason", "needs_input");
            }
            return jSONObjectR3.put("_own_words", true);
        }
        if (!(abstractC4226ff3 instanceof C3691df2)) {
            throw new C6288nN();
        }
        C3691df2 c3691df2 = (C3691df2) abstractC4226ff3;
        C7739sm2 c7739sm2 = c3691df2.a;
        StringBuilder sb = new StringBuilder();
        sb.append(c3691df2.d ? "Tumne Boss ki jagah dice phenka (app ne): " : "Boss ka dice (app ne phenka): ");
        sb.append(c7739sm2.b + " aaya. " + AbstractC9320yg2.f(c7739sm2) + ". ");
        ArrayList arrayListQ = AbstractC6190n03.q(c7739sm2, c3691df2.b);
        List list2 = c3691df2.c;
        String strE = AbstractC9320yg2.e(arrayListQ, c7739sm2, list2);
        if (strE.length() <= 0) {
            strE = null;
        }
        if (strE != null) {
            sb.append(strE);
            sb.append(' ');
        }
        boolean z = c7739sm2.i;
        if (z) {
            sb.append(AbstractC9320yg2.c(c7739sm2.a, list2));
            sb.append(" Jeet ya haar pe dil se ek-do line bolo, aur poochho ek game aur? ");
        } else {
            sb.append(AbstractC9320yg2.g(c7739sm2, list2));
            sb.append(' ');
        }
        sb.append(AbstractC9320yg2.l(c7739sm2.j, list2));
        sb.append(' ');
        if (!z) {
            sb.append("Ek chhoti line bolo, lambi commentary nahi. ");
        }
        c8516vg3.getClass();
        sb.append(g(zBooleanValue));
        sb.append(" Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
        return AbstractC0094Ax.r("success", "message", sb.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public Object u(InterfaceC4174fU interfaceC4174fU) {
        LB2 lb2;
        JSONObject jSONObject;
        if (interfaceC4174fU instanceof LB2) {
            lb2 = (LB2) interfaceC4174fU;
            int i = lb2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                lb2.U = i - Integer.MIN_VALUE;
            } else {
                lb2 = new LB2(this, interfaceC4174fU);
            }
        } else {
            lb2 = new LB2(this, interfaceC4174fU);
        }
        Object obj = lb2.S;
        XU xu = XU.O;
        int i2 = lb2.U;
        if (i2 == 0) {
            Gg3.i(obj);
            JSONObject jSONObjectW = w(new Intent("android.intent.action.SHOW_ALARMS"), "Alarms khol diye.");
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            MB2 mb2 = new MB2(this, null);
            lb2.getClass();
            lb2.R = jSONObjectW;
            lb2.U = 1;
            Object objH = AbstractC5030if3.h(executorC8203uX, mb2, lb2);
            if (objH == xu) {
                return xu;
            }
            jSONObject = jSONObjectW;
            obj = objH;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject = lb2.R;
            Gg3.i(obj);
        }
        C5802lZ1 c5802lZ1 = (C5802lZ1) obj;
        if (c5802lZ1 == null) {
            return jSONObject;
        }
        ArrayList arrayListA = c5802lZ1.a();
        ArrayList arrayList = arrayListA.isEmpty() ^ true ? arrayListA : null;
        try {
            jSONObject.put("message", AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{jSONObject.optString("message"), c5802lZ1.b(), arrayList != null ? "Mere apne alarm wale kaam/reminders:\n".concat(AbstractC6552oM.Q(arrayList, "\n", null, null, new C2316Wg2(c5802lZ1, 11), 30)) : null}), "\n\n", null, null, null, 62));
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x018a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x018b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object v(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7980tg2 c7980tg2;
        String str;
        int iIntValue;
        C8516vg2 c8516vg2;
        C8516vg2 c8516vg3;
        C4494gf2 c4494gf2;
        C8516vg2 c8516vg4;
        JSONObject jSONObjectR;
        C4499gg2 c4499gg2;
        Object objC;
        C4499gg2 c4499gg3;
        C8516vg2 c8516vg5;
        if (interfaceC4174fU instanceof C7980tg2) {
            c7980tg2 = (C7980tg2) interfaceC4174fU;
            int i = c7980tg2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7980tg2.W = i - Integer.MIN_VALUE;
            } else {
                c7980tg2 = new C7980tg2(this, interfaceC4174fU);
            }
        } else {
            c7980tg2 = new C7980tg2(this, interfaceC4174fU);
        }
        Object objF = c7980tg2.U;
        XU xu = XU.O;
        int i2 = c7980tg2.W;
        C6909pg2 c6909pg2 = d;
        if (i2 == 0) {
            Gg3.i(objF);
            C1169Lf2 c1169Lf2 = C1169Lf2.a;
            boolean zB = C1169Lf2.b();
            Context context = this.b;
            if (zB) {
                c7980tg2.R = this;
                c7980tg2.W = 1;
                objF = c6909pg2.c(c7980tg2, context, "play_room");
                if (objF == xu) {
                    return xu;
                }
                c8516vg4 = this;
                boolean zBooleanValue = ((Boolean) objF).booleanValue();
                c8516vg4.getClass();
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi ek dost ke saath saanp-seedhi chal rahi hai; nayi game pehle ye khatam ho ke. ", g(zBooleanValue), " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana."), false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
                return jSONObjectR;
            }
            Integer num = null;
            if (jSONObject.has("players")) {
                str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
                Double d2 = new Double(jSONObject.optDouble("players"));
                if (!(!Double.isNaN(d2.doubleValue()))) {
                    d2 = null;
                }
                if (d2 != null) {
                    num = new Integer((int) d2.doubleValue());
                }
            } else {
                str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
            }
            boolean zOptBoolean = jSONObject.optBoolean("new_game", false);
            C8511vf2 c8511vf2 = C8511vf2.a;
            C4494gf2 c4494gf3 = (C4494gf2) C8511vf2.e.O.getValue();
            if (c4494gf3.b && num == null && !zOptBoolean) {
                c7980tg2.R = this;
                c7980tg2.S = c4494gf3;
                c7980tg2.W = 2;
                objF = d.c(c7980tg2, context, "snakes");
                if (objF == xu) {
                    return xu;
                }
                c8516vg3 = this;
                c4494gf2 = c4494gf3;
                boolean zBooleanValue2 = ((Boolean) objF).booleanValue();
                C4499gg2 c4499gg4 = c4494gf2.c;
                List list = AbstractC9320yg2.a;
                C8511vf2 c8511vf3 = C8511vf2.a;
                int i3 = c4499gg4.a;
                String strL = AbstractC9320yg2.l(c4499gg4, C8511vf2.l(i3));
                c8516vg3.getClass();
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.k("Pehle se ek game chal rahi hai (", i3, " khiladi), wahi saamne khol di. ", strL, " "), B(c4499gg4), " ", g(zBooleanValue2), str), true);
            }
            if (num != null && !new ZB0(2, 4, 1).e(num.intValue())) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Saanp-seedhi 2 se 4 khiladi me hoti hai. Boss se poochho kitne (2, 3 ya 4).", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            iIntValue = num != null ? num.intValue() : 2;
            c7980tg2.R = this;
            c7980tg2.T = iIntValue;
            c7980tg2.W = 3;
            objF = c8511vf2.f(iIntValue, c7980tg2);
            if (objF == xu) {
                return xu;
            }
            c8516vg2 = this;
            c4499gg2 = (C4499gg2) objF;
            Context context2 = c8516vg2.b;
            c7980tg2.R = c8516vg2;
            c7980tg2.S = c4499gg2;
            c7980tg2.T = iIntValue;
            c7980tg2.W = 4;
            objC = d.c(c7980tg2, context2, "snakes");
            if (objC == xu) {
                return xu;
            }
            c4499gg3 = c4499gg2;
            objF = objC;
            c8516vg5 = c8516vg2;
        } else {
            if (i2 == 1) {
                c8516vg4 = c7980tg2.R;
                Gg3.i(objF);
                boolean zBooleanValue3 = ((Boolean) objF).booleanValue();
                c8516vg4.getClass();
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi ek dost ke saath saanp-seedhi chal rahi hai; nayi game pehle ye khatam ho ke. ", g(zBooleanValue3), " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana."), false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
                return jSONObjectR;
            }
            if (i2 == 2) {
                c4494gf2 = (C4494gf2) c7980tg2.S;
                c8516vg3 = c7980tg2.R;
                Gg3.i(objF);
                str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
                boolean zBooleanValue4 = ((Boolean) objF).booleanValue();
                C4499gg2 c4499gg5 = c4494gf2.c;
                List list2 = AbstractC9320yg2.a;
                C8511vf2 c8511vf4 = C8511vf2.a;
                int i4 = c4499gg5.a;
                String strL2 = AbstractC9320yg2.l(c4499gg5, C8511vf2.l(i4));
                c8516vg3.getClass();
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.k("Pehle se ek game chal rahi hai (", i4, " khiladi), wahi saamne khol di. ", strL2, " "), B(c4499gg5), " ", g(zBooleanValue4), str), true);
            }
            if (i2 == 3) {
                iIntValue = c7980tg2.T;
                c8516vg2 = c7980tg2.R;
                Gg3.i(objF);
                str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
                c4499gg2 = (C4499gg2) objF;
                Context context3 = c8516vg2.b;
                c7980tg2.R = c8516vg2;
                c7980tg2.S = c4499gg2;
                c7980tg2.T = iIntValue;
                c7980tg2.W = 4;
                objC = d.c(c7980tg2, context3, "snakes");
                if (objC == xu) {
                    return xu;
                }
                c4499gg3 = c4499gg2;
                objF = objC;
                c8516vg5 = c8516vg2;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iIntValue = c7980tg2.T;
                c4499gg3 = (C4499gg2) c7980tg2.S;
                c8516vg5 = c7980tg2.R;
                Gg3.i(objF);
                str = " Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.";
            }
        }
        boolean zBooleanValue5 = ((Boolean) objF).booleanValue();
        String strQ = AbstractC6552oM.Q(AbstractC9316yf3.o(1, iIntValue), ", ", null, null, C5395k22.t0, 30);
        String str2 = iIntValue > 2 ? "yaan" : "";
        c8516vg5.getClass();
        String strB = B(c4499gg3);
        String strG = g(zBooleanValue5);
        StringBuilder sbK = AbstractC0094Ax.k("Nayi saanp-seedhi shuru: ", iIntValue, " khiladi. Boss ki laal goti; tumhari goti", str2, ": ");
        AbstractC0707Gu0.p(sbK, strQ, " (app tumhari baari khud phenkega, thoda ruk ke). Sab abhi board ke bahar (0). ", strB, " Boss 'dice phenko' bolein to snakes_roll. ");
        return AbstractC0094Ax.r("success", "message", NK.h(sbK, strG, str), true);
    }

    public JSONObject w(Intent intent, String str) {
        try {
            this.b.startActivity(intent.addFlags(268435456));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", str);
            return jSONObject;
        } catch (Exception e) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye kaam karne wali app nahi mili (", e.getMessage(), ")."), false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object x(InterfaceC4174fU interfaceC4174fU) {
        C8077u30 c8077u30;
        String strF;
        C8770wd3 c8770wd3;
        int i;
        String str;
        C7854tC2 c7854tC2;
        if (interfaceC4174fU instanceof C8077u30) {
            c8077u30 = (C8077u30) interfaceC4174fU;
            int i2 = c8077u30.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8077u30.Y = i2 - Integer.MIN_VALUE;
            } else {
                c8077u30 = new C8077u30(this, interfaceC4174fU);
            }
        } else {
            c8077u30 = new C8077u30(this, interfaceC4174fU);
        }
        Object obj = c8077u30.W;
        Serializable serializable = XU.O;
        int i3 = c8077u30.Y;
        if (i3 == 0) {
            Gg3.i(obj);
            C7273r30 c7273r30Z = C7273r30.c.z(this.b);
            if (!c7273r30Z.a()) {
                return AbstractC0094Ax.r("success", "message", "Driving mode abhi OFF hai — calls normal aa rahe hain.", true);
            }
            long j = c7273r30Z.b.getLong("since", 0L);
            strF = j > 0 ? AbstractC2951au1.f(AbstractC9316yf3.c((System.currentTimeMillis() - j) / 60000, 0L), " (", " minute se)") : "";
            C7854tC2 c7854tC3 = C7854tC2.a;
            c8770wd3 = C8770wd3.R;
            String strD = c7273r30Z.d();
            c8077u30.R = c7854tC3;
            c8077u30.S = strF;
            c8077u30.T = c8770wd3;
            c8077u30.U = strD;
            c8077u30.V = 1;
            c8077u30.Y = 1;
            Serializable serializableR = r(c8077u30);
            if (serializableR == serializable) {
                return serializable;
            }
            i = 1;
            str = strD;
            obj = serializableR;
            c7854tC2 = c7854tC3;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c8077u30.V;
            str = c8077u30.U;
            c8770wd3 = c8077u30.T;
            strF = c8077u30.S;
            c7854tC2 = c8077u30.R;
            Gg3.i(obj);
        }
        boolean z = i != 0;
        c8770wd3.getClass();
        return C7854tC2.c(c7854tC2, z, AbstractC6079mb1.f("Driving mode ON hai", strF, ". Har call kat raha hai aur caller ko ye SMS ja raha hai: \"", C8770wd3.Z(str, (String) obj), "\""));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x010f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    /* JADX WARN: Code duplicated, block: B:49:0x011d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object y(InterfaceC4174fU interfaceC4174fU) {
        C8248ug2 c8248ug2;
        C8516vg2 c8516vg2;
        C2893ag2 c2893ag2;
        C8516vg2 c8516vg3;
        ArrayList arrayListJ;
        StringBuilder sb;
        C4499gg2 c4499gg2;
        Integer num;
        String strE;
        C4494gf2 c4494gf2;
        C4499gg2 c4499gg3;
        C4494gf2 c4494gf3;
        boolean zBooleanValue;
        C8516vg2 c8516vg4;
        Object objC;
        C4499gg2 c4499gg4;
        if (interfaceC4174fU instanceof C8248ug2) {
            c8248ug2 = (C8248ug2) interfaceC4174fU;
            int i = c8248ug2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8248ug2.W = i - Integer.MIN_VALUE;
            } else {
                c8248ug2 = new C8248ug2(this, interfaceC4174fU);
            }
        } else {
            c8248ug2 = new C8248ug2(this, interfaceC4174fU);
        }
        Object objM = c8248ug2.U;
        XU xu = XU.O;
        int i2 = c8248ug2.W;
        C6909pg2 c6909pg2 = d;
        if (i2 == 0) {
            Gg3.i(objM);
            C1169Lf2 c1169Lf2 = C1169Lf2.a;
            C2893ag2 c2893ag3 = (C2893ag2) C1169Lf2.f.getValue();
            if (c2893ag3 != null && (c2893ag3.b() || c2893ag3.k != null)) {
                c8248ug2.R = this;
                c8248ug2.S = c2893ag3;
                c8248ug2.W = 1;
                Object objC2 = c6909pg2.c(c8248ug2, this.b, "play_room");
                if (objC2 == xu) {
                    return xu;
                }
                c2893ag2 = c2893ag3;
                objM = objC2;
                c8516vg3 = this;
                boolean zBooleanValue2 = ((Boolean) objM).booleanValue();
                C1169Lf2 c1169Lf3 = C1169Lf2.a;
                arrayListJ = C1169Lf2.j(c2893ag2);
                sb = new StringBuilder("Dost ke saath saanp-seedhi. ");
                List list = AbstractC9320yg2.a;
                c4499gg2 = c2893ag2.f;
                sb.append(AbstractC9320yg2.l(c4499gg2, arrayListJ));
                sb.append(' ');
                num = c4499gg2.e;
                if (num != null) {
                    sb.append(AbstractC9320yg2.c(num.intValue(), arrayListJ));
                    sb.append(' ');
                } else {
                    if (c2893ag2.i) {
                        strE = "Ab Boss ki baari.";
                    } else {
                        strE = AbstractC6079mb1.e("Ab ", AbstractC9320yg2.m(c4499gg2.c, arrayListJ), " ki baari.");
                    }
                    sb.append(strE);
                    sb.append(' ');
                }
                c8516vg3.getClass();
                sb.append(g(zBooleanValue2));
                sb.append(" Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
                return AbstractC0094Ax.r("success", "message", sb.toString(), true);
            }
            C8511vf2 c8511vf2 = C8511vf2.a;
            c8248ug2.R = this;
            c8248ug2.W = 2;
            objM = c8511vf2.m(c8248ug2);
            if (objM == xu) {
                return xu;
            }
            c8516vg2 = this;
            c4494gf2 = (C4494gf2) objM;
            c4499gg3 = c4494gf2.c;
            if (c4499gg3 != null) {
                Context context = c8516vg2.b;
                c8248ug2.R = c8516vg2;
                c8248ug2.S = c4494gf2;
                c8248ug2.T = c4499gg3;
                c8248ug2.W = 3;
                objC = d.c(c8248ug2, context, "snakes");
                if (objC == xu) {
                    return xu;
                }
                c4499gg4 = c4499gg3;
                C8516vg2 c8516vg5 = c8516vg2;
                c4494gf3 = c4494gf2;
                objM = objC;
                c8516vg4 = c8516vg5;
                zBooleanValue = ((Boolean) objM).booleanValue();
                c4499gg3 = c4499gg4;
            } else {
                C8516vg2 c8516vg6 = c8516vg2;
                c4494gf3 = c4494gf2;
                zBooleanValue = false;
                c8516vg4 = c8516vg6;
            }
        } else {
            if (i2 == 1) {
                c2893ag2 = (C2893ag2) c8248ug2.S;
                c8516vg3 = c8248ug2.R;
                Gg3.i(objM);
                boolean zBooleanValue3 = ((Boolean) objM).booleanValue();
                C1169Lf2 c1169Lf4 = C1169Lf2.a;
                arrayListJ = C1169Lf2.j(c2893ag2);
                sb = new StringBuilder("Dost ke saath saanp-seedhi. ");
                List list2 = AbstractC9320yg2.a;
                c4499gg2 = c2893ag2.f;
                sb.append(AbstractC9320yg2.l(c4499gg2, arrayListJ));
                sb.append(' ');
                num = c4499gg2.e;
                if (num != null) {
                    sb.append(AbstractC9320yg2.c(num.intValue(), arrayListJ));
                    sb.append(' ');
                } else {
                    if (c2893ag2.i) {
                        strE = "Ab Boss ki baari.";
                    } else {
                        strE = AbstractC6079mb1.e("Ab ", AbstractC9320yg2.m(c4499gg2.c, arrayListJ), " ki baari.");
                    }
                    sb.append(strE);
                    sb.append(' ');
                }
                c8516vg3.getClass();
                sb.append(g(zBooleanValue3));
                sb.append(" Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
                return AbstractC0094Ax.r("success", "message", sb.toString(), true);
            }
            if (i2 == 2) {
                c8516vg2 = c8248ug2.R;
                Gg3.i(objM);
                c4494gf2 = (C4494gf2) objM;
                c4499gg3 = c4494gf2.c;
                if (c4499gg3 != null) {
                    Context context2 = c8516vg2.b;
                    c8248ug2.R = c8516vg2;
                    c8248ug2.S = c4494gf2;
                    c8248ug2.T = c4499gg3;
                    c8248ug2.W = 3;
                    objC = d.c(c8248ug2, context2, "snakes");
                    if (objC == xu) {
                        return xu;
                    }
                    c4499gg4 = c4499gg3;
                    C8516vg2 c8516vg7 = c8516vg2;
                    c4494gf3 = c4494gf2;
                    objM = objC;
                    c8516vg4 = c8516vg7;
                } else {
                    C8516vg2 c8516vg8 = c8516vg2;
                    c4494gf3 = c4494gf2;
                    zBooleanValue = false;
                    c8516vg4 = c8516vg8;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4499gg4 = c8248ug2.T;
                c4494gf3 = (C4494gf2) c8248ug2.S;
                c8516vg4 = c8248ug2.R;
                Gg3.i(objM);
            }
            zBooleanValue = ((Boolean) objM).booleanValue();
            c4499gg3 = c4499gg4;
        }
        C4767hg2 c4767hg2 = c4494gf3.h;
        String strL = AbstractC3708dj.l(AbstractC6079mb1.h("Boss ka record tumhare khilaf: ", c4767hg2.a, " games, "), c4767hg2.b, " jeete.");
        if (c4499gg3 == null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi koi saanp-seedhi nahi chal rahi. ", strL, " Shuru karni ho to snakes_start."), true);
        }
        C8511vf2 c8511vf3 = C8511vf2.a;
        ArrayList arrayListL = C8511vf2.l(c4499gg3.a);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC9320yg2.l(c4499gg3, arrayListL));
        sb2.append(' ');
        if (c4499gg3.b()) {
            sb2.append(AbstractC9320yg2.c(c4499gg3.e.intValue(), arrayListL));
            sb2.append(" Nayi game ke liye snakes_start. ");
        } else {
            c8516vg4.getClass();
            sb2.append(B(c4499gg3));
            sb2.append(' ');
        }
        sb2.append(strL);
        sb2.append(' ');
        c8516vg4.getClass();
        sb2.append(g(zBooleanValue));
        sb2.append(" Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
        return AbstractC0094Ax.r("success", "message", sb2.toString(), true);
    }

    public boolean z(int i, String str, int i2) {
        Object nu1;
        Context context = this.b;
        try {
            if (!WM0.w.v(context).s()) {
                return false;
            }
            if (!BQ2.a(i, str, AbstractC6552oM.c0(UH0.b(3, 0L), Collections.singletonList(UH0.d(UH0.a, 0L, 3))))) {
                return false;
            }
            C7945tZ1 c7945tZ1L = C7945tZ1.e.l(context);
            long jO = o(i, i2) + 20000;
            EnumC7142qZ1 enumC7142qZ1 = EnumC7142qZ1.WAKEUP;
            List<C7409rZ1> listA = c7945tZ1L.a();
            if (!listA.isEmpty()) {
                for (C7409rZ1 c7409rZ1 : listA) {
                    if (c7409rZ1.b == enumC7142qZ1 && c7409rZ1.d == jO) {
                        return true;
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C7409rZ1 c7409rZ1B = c7945tZ1L.b(new B8(jO, jCurrentTimeMillis, str));
            if (c7409rZ1B == null) {
                return false;
            }
            AbstractC8909x83.b(context, c7409rZ1B, jO);
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("TASK wake-up stored id=" + c7409rZ1B.a + " in_s=" + ((jO - jCurrentTimeMillis) / ((long) 1000)));
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }
}
