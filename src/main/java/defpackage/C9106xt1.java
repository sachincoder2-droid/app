package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.getmaya.android.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9106xt1 {
    public static final C2544Yl2 a;
    public static final C2544Yl2 b;
    public static final C2544Yl2 c;
    public static final C2544Yl2 d;
    public static final C2544Yl2 e;
    public static final C2544Yl2 f;
    public static final C2544Yl2 g;
    public static final C2544Yl2 h;
    public static final C2544Yl2 i;
    public static final C2544Yl2 j;
    public static final Handler k;
    public static final C8791wi l;
    public static InterfaceC0139Bi0 m;
    public static EnumC9374yt1 n;
    public static int o;
    public static int p;
    public static boolean q;
    public static Context r;
    public static MediaPlayer s;
    public static AudioFocusRequest t;
    public static final AudioAttributes u;

    static {
        C2544Yl2 c2544Yl2A = U63.a(null);
        a = c2544Yl2A;
        Boolean bool = Boolean.FALSE;
        C2544Yl2 c2544Yl2A2 = U63.a(bool);
        b = c2544Yl2A2;
        C2544Yl2 c2544Yl2A3 = U63.a(bool);
        c = c2544Yl2A3;
        d = c2544Yl2A;
        e = c2544Yl2A2;
        f = c2544Yl2A3;
        C2544Yl2 c2544Yl2A4 = U63.a(null);
        g = c2544Yl2A4;
        C2544Yl2 c2544Yl2A5 = U63.a(V50.O);
        h = c2544Yl2A5;
        i = c2544Yl2A4;
        j = c2544Yl2A5;
        k = new Handler(Looper.getMainLooper());
        l = new C8791wi();
        m = C0880Il1.o0;
        u = new AudioAttributes.Builder().setUsage(1).setContentType(1).build();
    }

    public static void a(Context context, EnumC9642zt1 enumC9642zt1, int i2, InterfaceC0139Bi0 interfaceC0139Bi0, int i3) {
        List listSingletonList;
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        if ((i3 & 8) != 0) {
            interfaceC0139Bi0 = C0880Il1.n0;
        }
        switch (enumC9642zt1.ordinal()) {
            case 0:
                listSingletonList = Collections.singletonList(new C0184Bt1(EnumC9374yt1.KEY_SAY, null, 0, 6));
                break;
            case 1:
                listSingletonList = Collections.singletonList(new C0184Bt1(EnumC9374yt1.KEY_HAVE, null, 0, 6));
                break;
            case 2:
                listSingletonList = Collections.singletonList(new C0184Bt1(EnumC9374yt1.KEY_SKIP, null, 0, 6));
                break;
            case 3:
                listSingletonList = AbstractC6820pM.i(new C0184Bt1(EnumC9374yt1.PERM_SAY, null, 0, 6), new C0184Bt1(EnumC9374yt1.PERM_TRUST, null, 0, 6));
                break;
            case 4:
                listSingletonList = Collections.singletonList(new C0184Bt1(EnumC9374yt1.PERM_MIC_NO, null, 0, 6));
                break;
            case 5:
                listSingletonList = Collections.singletonList(new C0184Bt1(EnumC9374yt1.PERM_DONE, null, 0, 6));
                break;
            case 6:
                listSingletonList = Collections.singletonList(new C0184Bt1(EnumC9374yt1.RESTRICTED_HELP, null, i2, 2));
                break;
            case 7:
                listSingletonList = AbstractC6820pM.i(new C0184Bt1(EnumC9374yt1.ACCESS_SAY, null, 0, 6), new C0184Bt1(EnumC9374yt1.ACCESS_TRUST, null, 0, 6), new C0184Bt1(EnumC9374yt1.ACCESS_BATTERY, EnumC0080At1.O, 0, 4));
                break;
            case 8:
                listSingletonList = Collections.singletonList(new C0184Bt1(EnumC9374yt1.ACCESS_DONE, null, 0, 6));
                break;
            case 9:
                listSingletonList = Collections.singletonList(new C0184Bt1(EnumC9374yt1.HOME_HELLO, null, 0, 6));
                break;
            default:
                throw new C6288nN();
        }
        f(context, listSingletonList, interfaceC0139Bi0, enumC9642zt1.name());
    }

    public static void b() {
        o++;
        n = null;
        d();
    }

    public static void c(Context context) {
        if (q) {
            return;
        }
        q = true;
        r = context.getApplicationContext();
        boolean z = false;
        try {
            z = context.getApplicationContext().getSharedPreferences("maya_first_run", 0).getBoolean("onb_voice_muted", false);
        } catch (Exception unused) {
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        C2544Yl2 c2544Yl2 = b;
        c2544Yl2.getClass();
        c2544Yl2.j(null, boolValueOf);
    }

    public static void d() {
        Object nu1;
        Object nu2;
        int i2;
        Object nu3;
        String str = "en";
        final Context context = r;
        if (context == null) {
            return;
        }
        while (true) {
            C8791wi c8791wi = l;
            if (!(!c8791wi.isEmpty())) {
                n = null;
                e();
                return;
            }
            C0184Bt1 c0184Bt1 = (C0184Bt1) c8791wi.o();
            EnumC9374yt1 enumC9374yt1 = c0184Bt1.a;
            EnumC0080At1 enumC0080At1 = c0184Bt1.b;
            if (enumC0080At1 != null) {
                try {
                    nu3 = (Boolean) m.k(enumC0080At1);
                    nu3.getClass();
                } catch (Throwable th) {
                    nu3 = new NU1(th);
                }
                Object obj = Boolean.FALSE;
                if (nu3 instanceof NU1) {
                    nu3 = obj;
                }
                if (!((Boolean) nu3).booleanValue()) {
                    continue;
                }
            }
            boolean zG = g(context, c0184Bt1);
            if (!enumC9374yt1.R || !zG) {
                final EnumC9374yt1 enumC9374yt2 = c0184Bt1.a;
                if (enumC9374yt2.R) {
                    try {
                        context.getApplicationContext().getSharedPreferences("maya_first_run", 0).edit().putBoolean(c0184Bt1.a(), true).apply();
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Object obj2 = BG2.a;
                    nu1 = BG2.c(context).O;
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                String str2 = (String) nu1;
                char c2 = AbstractC2894ag3.b(str2 != null ? AbstractC5868ln2.s0(str2).toString() : null, "en") ? (char) 2 : (char) 1;
                int i3 = c2 == 2 ? enumC9374yt2.U : enumC9374yt2.T;
                try {
                    nu2 = Boolean.valueOf(AbstractC3429cg3.b(context));
                } catch (Throwable th3) {
                    nu2 = new NU1(th3);
                }
                Object obj3 = Boolean.FALSE;
                if (nu2 instanceof NU1) {
                    nu2 = obj3;
                }
                boolean zBooleanValue = ((Boolean) nu2).booleanValue();
                boolean z = (((Boolean) b.getValue()).booleanValue() || zBooleanValue) ? false : true;
                n = enumC9374yt2;
                int i4 = p + 1;
                p = i4;
                C8838wt1 c8838wt1 = new C8838wt1(enumC9374yt2, i4, SystemClock.uptimeMillis(), i3);
                C2544Yl2 c2544Yl2 = a;
                c2544Yl2.getClass();
                c2544Yl2.j(null, c8838wt1);
                final int i5 = o + 1;
                o = i5;
                Handler handler = k;
                String str3 = enumC9374yt2.O;
                if (z) {
                    boolean z2 = c2 == 2;
                    switch (enumC9374yt2.ordinal()) {
                        case 0:
                            i2 = !z2 ? R.raw.onb_hi_key_say : R.raw.onb_en_key_say;
                            break;
                        case 1:
                            i2 = !z2 ? R.raw.onb_hi_key_ok : R.raw.onb_en_key_ok;
                            break;
                        case 2:
                            i2 = !z2 ? R.raw.onb_hi_key_bad : R.raw.onb_en_key_bad;
                            break;
                        case 3:
                            i2 = !z2 ? R.raw.onb_hi_key_have : R.raw.onb_en_key_have;
                            break;
                        case 4:
                            i2 = !z2 ? R.raw.onb_hi_key_skip : R.raw.onb_en_key_skip;
                            break;
                        case 5:
                            i2 = !z2 ? R.raw.onb_hi_perm_say : R.raw.onb_en_perm_say;
                            break;
                        case 6:
                            i2 = !z2 ? R.raw.onb_hi_perm_trust : R.raw.onb_en_perm_trust;
                            break;
                        case 7:
                            i2 = !z2 ? R.raw.onb_hi_perm_mic_no : R.raw.onb_en_perm_mic_no;
                            break;
                        case 8:
                            i2 = !z2 ? R.raw.onb_hi_perm_done : R.raw.onb_en_perm_done;
                            break;
                        case 9:
                            i2 = !z2 ? R.raw.onb_hi_restricted_help : R.raw.onb_en_restricted_help;
                            break;
                        case 10:
                            i2 = !z2 ? R.raw.onb_hi_access_say : R.raw.onb_en_access_say;
                            break;
                        case 11:
                            i2 = !z2 ? R.raw.onb_hi_access_trust : R.raw.onb_en_access_trust;
                            break;
                        case 12:
                            i2 = !z2 ? R.raw.onb_hi_access_battery : R.raw.onb_en_access_battery;
                            break;
                        case TYPE_UINT32_VALUE:
                            i2 = !z2 ? R.raw.onb_hi_access_done : R.raw.onb_en_access_done;
                            break;
                        case TYPE_ENUM_VALUE:
                            i2 = !z2 ? R.raw.onb_hi_home_hello : R.raw.onb_en_home_hello;
                            break;
                        default:
                            throw new C6288nN();
                    }
                    try {
                        MediaPlayer mediaPlayer = new MediaPlayer();
                        mediaPlayer.setAudioAttributes(u);
                        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = context.getResources().openRawResourceFd(i2);
                        try {
                            mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                            AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, null);
                            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: ut1
                                @Override // android.media.MediaPlayer.OnPreparedListener
                                public final void onPrepared(MediaPlayer mediaPlayer2) {
                                    Object nu4;
                                    int i6;
                                    Context context2 = context;
                                    if (i5 == C9106xt1.o && C9106xt1.s == mediaPlayer2) {
                                        try {
                                            Object systemService = context2.getSystemService("audio");
                                            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                                            if (audioManager != null) {
                                                AudioFocusRequest audioFocusRequestBuild = C9106xt1.t;
                                                if (audioFocusRequestBuild == null) {
                                                    audioFocusRequestBuild = new AudioFocusRequest.Builder(3).setAudioAttributes(C9106xt1.u).build();
                                                    C9106xt1.t = audioFocusRequestBuild;
                                                }
                                                try {
                                                    audioManager.requestAudioFocus(audioFocusRequestBuild);
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            mediaPlayer2.start();
                                            C2544Yl2 c2544Yl3 = C9106xt1.c;
                                            Boolean bool = Boolean.TRUE;
                                            c2544Yl3.getClass();
                                            c2544Yl3.j(null, bool);
                                            C2544Yl2 c2544Yl4 = C9106xt1.a;
                                            C8838wt1 c8838wt2 = (C8838wt1) c2544Yl4.getValue();
                                            if (c8838wt2 != null && (i6 = c8838wt2.b) == C9106xt1.p) {
                                                C8838wt1 c8838wt3 = new C8838wt1(c8838wt2.a, i6, SystemClock.uptimeMillis(), c8838wt2.d);
                                                c2544Yl4.getClass();
                                                c2544Yl4.j(null, c8838wt3);
                                            }
                                            nu4 = UG2.a;
                                        } catch (Throwable th4) {
                                            nu4 = new NU1(th4);
                                        }
                                        Throwable thA = OU1.a(nu4);
                                        if (thA != null) {
                                            File file = AbstractC3806e6.a;
                                            AbstractC3806e6.c("ONBOARDING failed " + enumC9374yt2.O + " " + thA.getClass().getSimpleName());
                                            C2544Yl2 c2544Yl5 = C9106xt1.a;
                                            C9106xt1.i();
                                        }
                                    }
                                }
                            });
                            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: vt1
                                @Override // android.media.MediaPlayer.OnCompletionListener
                                public final void onCompletion(MediaPlayer mediaPlayer2) {
                                    int i6 = C9106xt1.o;
                                    int i7 = i5;
                                    if (i7 != i6) {
                                        return;
                                    }
                                    C2544Yl2 c2544Yl3 = C9106xt1.a;
                                    C9106xt1.i();
                                    C9106xt1.k.postDelayed(new RunnableC8034tt1(i7, 3), 450L);
                                }
                            });
                            mediaPlayer.setOnErrorListener(new C5981mD0(enumC9374yt2, i5));
                            s = mediaPlayer;
                            mediaPlayer.prepareAsync();
                            File file = AbstractC3806e6.a;
                            if (c2 == 1) {
                                str = "hi";
                            } else if (c2 != 2) {
                                throw null;
                            }
                            AbstractC3806e6.c("ONBOARDING played " + str3 + " lang=" + str);
                            handler.postDelayed(new RunnableC8034tt1(i5, 1), ((long) i3) + 1500);
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th4);
                                throw th5;
                            }
                        }
                    } catch (Exception e2) {
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("ONBOARDING failed " + str3 + " " + e2.getClass().getSimpleName());
                        i();
                        handler.postDelayed(new RunnableC8034tt1(i5, 2), ((long) i3) + ((long) 450));
                    }
                } else {
                    File file3 = AbstractC3806e6.a;
                    AbstractC3806e6.c("ONBOARDING skipped " + str3 + " " + (zBooleanValue ? "in_call" : "muted"));
                    handler.postDelayed(new RunnableC8034tt1(i5, 0), ((long) i3) + ((long) 450));
                }
                e();
                return;
            }
        }
    }

    public static void e() {
        Object obj;
        g.i(n);
        C8791wi c8791wi = l;
        if (c8791wi.isEmpty()) {
            obj = V50.O;
        } else {
            HashSet hashSet = new HashSet();
            Iterator it = c8791wi.iterator();
            while (it.hasNext()) {
                hashSet.add(((C0184Bt1) it.next()).a);
            }
            obj = hashSet;
        }
        C2544Yl2 c2544Yl2 = h;
        c2544Yl2.getClass();
        c2544Yl2.j(null, obj);
    }

    public static void f(Context context, List list, InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        int i2;
        c(context);
        r = context.getApplicationContext();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C0184Bt1 c0184Bt1 = (C0184Bt1) obj;
            EnumC9374yt1 enumC9374yt1 = c0184Bt1.a;
            boolean zG = g(context, c0184Bt1);
            if (!enumC9374yt1.R || !zG) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        EnumC9374yt1 enumC9374yt2 = n;
        EnumC9374yt1 enumC9374yt3 = ((C0184Bt1) AbstractC6552oM.I(arrayList)).a;
        C8791wi c8791wi = l;
        if (enumC9374yt2 == null || (i2 = enumC9374yt3.Q) == 2 || i2 == 3 || (enumC9374yt2.Q == 1 && enumC9374yt2.P != enumC9374yt3.P)) {
            o++;
            k.removeCallbacksAndMessages(null);
            i();
            n = null;
            c8791wi.clear();
            c8791wi.addAll(arrayList);
            m = interfaceC0139Bi0;
            d();
            return;
        }
        c8791wi.clear();
        c8791wi.addAll(arrayList);
        m = interfaceC0139Bi0;
        File file = AbstractC3806e6.a;
        EnumC9374yt1 enumC9374yt4 = n;
        AbstractC3806e6.c("ONBOARDING queued " + str + " behind " + (enumC9374yt4 != null ? enumC9374yt4.O : null));
        e();
    }

    public static boolean g(Context context, C0184Bt1 c0184Bt1) {
        Collection collectionSingletonList;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_first_run", 0);
            if (sharedPreferences.getBoolean(c0184Bt1.a(), false)) {
                return true;
            }
            int iOrdinal = c0184Bt1.a.ordinal();
            if (iOrdinal == 0) {
                collectionSingletonList = Collections.singletonList("welcome_key");
            } else if (iOrdinal != 5) {
                collectionSingletonList = iOrdinal != 14 ? Q50.O : Collections.singletonList("welcome_home");
            } else {
                collectionSingletonList = AbstractC6820pM.i("welcome_perms", "welcome_perms_first");
            }
            if (!collectionSingletonList.isEmpty()) {
                Iterator it = collectionSingletonList.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.getBoolean((String) it.next(), false)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static void h(Context context, boolean z) {
        c(context);
        Boolean boolValueOf = Boolean.valueOf(z);
        C2544Yl2 c2544Yl2 = b;
        c2544Yl2.getClass();
        c2544Yl2.j(null, boolValueOf);
        try {
            context.getApplicationContext().getSharedPreferences("maya_first_run", 0).edit().putBoolean("onb_voice_muted", z).apply();
        } catch (Throwable unused) {
        }
        if (z) {
            i();
        }
        File file = AbstractC3806e6.a;
        AbstractC6079mb1.k("ONBOARDING mute=", z);
    }

    public static void i() {
        AudioFocusRequest audioFocusRequest;
        MediaPlayer mediaPlayer = s;
        s = null;
        Boolean bool = Boolean.FALSE;
        C2544Yl2 c2544Yl2 = c;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setOnCompletionListener(null);
            } catch (Throwable unused) {
            }
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
            } catch (Throwable unused2) {
            }
            try {
                mediaPlayer.release();
            } catch (Throwable unused3) {
            }
        }
        Context context = r;
        if (context == null || (audioFocusRequest = t) == null) {
            return;
        }
        t = null;
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager == null) {
            return;
        }
        try {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
        } catch (Throwable unused4) {
        }
    }
}
