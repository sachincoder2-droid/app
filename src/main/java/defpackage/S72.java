package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import java.io.File;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class S72 {
    public static final C3066bK1 A;
    public static final C3066bK1 A0;
    public static final C3066bK1 B;
    public static final C3066bK1 B0;
    public static final C3066bK1 C;
    public static final C3066bK1 C0;
    public static final C3066bK1 D;
    public static final C3066bK1 D0;
    public static final C3066bK1 E;
    public static final C3066bK1 E0;
    public static final C3066bK1 F;
    public static final C3066bK1 F0;
    public static final C3066bK1 G;
    public static final C3066bK1 G0;
    public static final C3066bK1 H;
    public static final C3066bK1 H0;
    public static final C3066bK1 I;
    public static final C3066bK1 I0;
    public static final C3066bK1 J;
    public static final C3066bK1 J0;
    public static final C3066bK1 K;
    public static final C3066bK1 K0;
    public static final C3066bK1 L;
    public static final C3066bK1 L0;
    public static final C3066bK1 M;
    public static final String M0;
    public static final C3066bK1 N;
    public static final LQ1 N0;
    public static final C3066bK1 O;
    public static final String O0;
    public static final C3066bK1 P;
    public static final List P0;
    public static final C3066bK1 Q;
    public static final List Q0;
    public static final C3066bK1 R;
    public static final List R0;
    public static final C3066bK1 S;
    public static final List S0;
    public static final C3066bK1 T;
    public static final List T0;
    public static final C3066bK1 U;
    public static final AtomicBoolean U0;
    public static final C3066bK1 V;
    public static final C3639dU V0;
    public static final C3066bK1 W;
    public static volatile S72 W0;
    public static final C3066bK1 X;
    public static final C3066bK1 Y;
    public static final C3066bK1 Z;
    public static final C3066bK1 a0;
    public static final C3066bK1 b0;
    public static final C3066bK1 c0;
    public static final C3066bK1 d0;
    public static final C3066bK1 e0;
    public static final C3066bK1 f0;
    public static final C3809e62 g = new C3809e62();
    public static final C3066bK1 g0;
    public static final C2798aK1 h;
    public static final C3066bK1 h0;
    public static final C3066bK1 i;
    public static final C3066bK1 i0;
    public static final C3066bK1 j;
    public static final C3066bK1 j0;
    public static final C3066bK1 k;
    public static final C3066bK1 k0;
    public static final C3066bK1 l;
    public static final C3066bK1 l0;
    public static final C3066bK1 m;
    public static final C3066bK1 m0;
    public static final C3066bK1 n;
    public static final C3066bK1 n0;
    public static final C3066bK1 o;
    public static final C3066bK1 o0;
    public static final C3066bK1 p;
    public static final C3066bK1 p0;
    public static final C3066bK1 q;
    public static final C3066bK1 q0;
    public static final C3066bK1 r;
    public static final C3066bK1 r0;
    public static final C3066bK1 s;
    public static final C3066bK1 s0;
    public static final C3066bK1 t;
    public static final C3066bK1 t0;
    public static final C3066bK1 u;
    public static final C3066bK1 u0;
    public static final C3066bK1 v;
    public static final C3066bK1 v0;
    public static final C3066bK1 w;
    public static final C3066bK1 w0;
    public static final C3066bK1 x;
    public static final C3066bK1 x0;
    public static final C3066bK1 y;
    public static final C3066bK1 y0;
    public static final C3066bK1 z;
    public static final C3066bK1 z0;
    public final Context a;
    public final C3208br2 b;
    public final Set c;
    public volatile boolean d;
    public final C3639dU e;
    public final C0636Gc1 f;

    static {
        C7781sx0 c7781sx0 = new C7781sx0();
        FI1 fi1 = FI1.S;
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C7747so2 c7747so2B = F63.b();
        executorC8203uX.getClass();
        h = new C2798aK1(c7781sx0, fi1, AbstractC8746wY2.d(AbstractC1743Qt1.b(executorC8203uX, c7747so2B)));
        i = new C3066bK1("voice");
        j = new C3066bK1("model");
        k = new C3066bK1("coding_model");
        l = new C3066bK1("user_name");
        m = new C3066bK1("user_phone");
        n = new C3066bK1("user_gender");
        o = new C3066bK1("call_announce_enabled");
        p = new C3066bK1("call_sim_slot");
        q = new C3066bK1("youtube_channel");
        r = new C3066bK1("default_persona");
        s = new C3066bK1("girlfriend_mode");
        t = new C3066bK1("adult_birth_year");
        u = new C3066bK1("adult_age_ok");
        v = new C3066bK1("adult_terms_version");
        w = new C3066bK1("adult_ack_at");
        x = new C3066bK1("adult_rated_ack");
        y = new C3066bK1("r_rated_mode");
        z = new C3066bK1("memory_auto_save");
        A = new C3066bK1("persona_switch_delay");
        B = new C3066bK1("audio_media_mode");
        C = new C3066bK1("media_mode_all_v1");
        D = new C3066bK1("gf_default_new_install_v1");
        E = new C3066bK1("earpiece_mode");
        F = new C3066bK1("start_on_boot");
        G = new C3066bK1("echo_guard");
        H = new C3066bK1("awareness");
        I = new C3066bK1("awareness_sensitivity");
        J = new C3066bK1("awareness_follow_up_sec");
        K = new C3066bK1("awareness_owner_only");
        L = new C3066bK1("awareness_mute_media");
        M = new C3066bK1("awareness_jit_context");
        N = new C3066bK1("awareness_cloud_transcript");
        O = new C3066bK1("awareness_interjections");
        P = new C3066bK1("emotive_mode");
        Q = new C3066bK1("affective_dialog_insider");
        R = new C3066bK1("voice_engine_test");
        S = new C3066bK1("assistant_name");
        T = new C3066bK1("default_music_app");
        U = new C3066bK1("favorite_song");
        V = new C3066bK1("favorite_song_at");
        W = new C3066bK1("floating_orb_enabled");
        X = new C3066bK1("friday_voice");
        Y = new C3066bK1("venom_voice");
        Z = new C3066bK1("jarvis_voice");
        a0 = new C3066bK1("price_android");
        b0 = new C3066bK1("price_promax_monthly");
        c0 = new C3066bK1("price_promax_quarterly");
        d0 = new C3066bK1("price_promax_lifetime");
        e0 = new C3066bK1("price_buy_url");
        f0 = new C3066bK1("orb_style");
        g0 = new C3066bK1("avatar_character");
        h0 = new C3066bK1("wallpaper_character");
        i0 = new C3066bK1("overlay_character");
        j0 = new C3066bK1("orb_theme");
        k0 = new C3066bK1("orb_size_dp");
        l0 = new C3066bK1("orb_hud_main");
        m0 = new C3066bK1("orb_hud_core");
        n0 = new C3066bK1("orb_hud_rays_pct");
        o0 = new C3066bK1("orb_hud_ring");
        p0 = new C3066bK1("character_size_dp");
        q0 = new C3066bK1("home_uses_orb");
        r0 = new C3066bK1("avatar_on_low_ram");
        s0 = new C3066bK1("overlay_on_low_ram");
        t0 = new C3066bK1("edge_glow_enabled");
        u0 = new C3066bK1("language");
        v0 = new C3066bK1("country_code");
        w0 = new C3066bK1("vision_model");
        x0 = new C3066bK1("realistic_typing_enabled");
        y0 = new C3066bK1("realistic_typing_apps");
        z0 = new C3066bK1("typing_speed");
        A0 = new C3066bK1("coding_realistic_enabled");
        B0 = new C3066bK1("streak_count");
        C0 = new C3066bK1("last_open_day");
        D0 = new C3066bK1("license_key");
        E0 = new C3066bK1("license_last_verified");
        F0 = new C3066bK1("free_usage_date");
        G0 = new C3066bK1("free_usage_ms");
        H0 = new C3066bK1("session_envelope");
        I0 = new C3066bK1("session_cached_at");
        J0 = new C3066bK1("session_cached_elapsed");
        K0 = new C3066bK1("proof_envelope");
        L0 = new C3066bK1("proof_cached_at");
        M0 = AbstractC6552oM.Q(AbstractC6820pM.i("com.google.android.keep", "com.google.android.apps.docs.editors.docs", "com.samsung.android.app.notes", "com.termux", "net.gsantner.markor", "com.foxdebug.acode", "org.jotdown.jota"), ",", null, null, null, 62);
        N0 = new LQ1("AIza[0-9A-Za-z_-]{35}|AQ\\.[0-9A-Za-z_.-]{20,}");
        XO0 xo0 = XO0.FAST;
        O0 = "models/gemini-3.1-flash-live-preview";
        P0 = AbstractC6820pM.i(new C5911ly1("gemini-3.8-flash", "3.8 Flash"), new C5911ly1("gemini-3.7-flash", "3.7 Flash"), new C5911ly1("gemini-3.6-flash", "3.6 Flash"), new C5911ly1("gemini-3.5-flash-lite", "3.5 Flash Lite"), new C5911ly1("gemini-3.1-flash-lite", "3.1 Flash Lite"), new C5911ly1("gemini-2.5-flash-lite", "2.5 Flash Lite"));
        Q0 = AbstractC6820pM.i(new C5911ly1("youtube_music", "YT Music"), new C5911ly1("spotify", "Spotify"), new C5911ly1("youtube", "YouTube"));
        R0 = AbstractC6820pM.i(new C4714hV("91", "🇮🇳 India (+91)"), new C4714hV("977", "🇳🇵 Nepal (+977)"), new C4714hV("880", "🇧🇩 Bangladesh (+880)"), new C4714hV("92", "🇵🇰 Pakistan (+92)"), new C4714hV("94", "🇱🇰 Sri Lanka (+94)"), new C4714hV("975", "🇧🇹 Bhutan (+975)"), new C4714hV("960", "🇲🇻 Maldives (+960)"), new C4714hV("93", "🇦🇫 Afghanistan (+93)"), new C4714hV("971", "🇦🇪 UAE (+971)"), new C4714hV("966", "🇸🇦 Saudi Arabia (+966)"), new C4714hV("1", "🇺🇸 USA/Canada (+1)"), new C4714hV("44", "🇬🇧 UK (+44)"));
        S0 = AbstractC6820pM.i(new QH0(80, "hinglish", "Hinglish (Hindi + English) — default", (String) null, "Hinglish", "Latin", false), new QH0(80, "hi", "हिन्दी (Hindi)", "hi-IN", "Hindi", "Devanagari", false), new QH0(64, "bho", "भोजपुरी (Bhojpuri)", (String) null, "Bhojpuri", "Devanagari", true), new QH0(64, "bgc", "हरियाणवी (Haryanvi)", (String) null, "Haryanvi", "Devanagari", true), new QH0(64, "raj", "राजस्थानी / मारवाड़ी (Rajasthani)", (String) null, "Rajasthani", "Devanagari", true), new QH0(80, "en", "English (India)", "en-IN", "English", "Latin", false), new QH0(80, "pa", "ਪੰਜਾਬੀ (Punjabi)", "pa", "Punjabi", "Gurmukhi", false), new QH0(80, "bn", "বাংলা (Bengali)", "bn-IN", "Bengali", "Bengali", false), new QH0(80, "bn_bd", "বাংলা — বাংলাদেশ (Bangla, Bangladesh)", "bn-BD", "Bengali (Bangladesh)", "Bengali", false), new QH0(80, "as", "অসমীয়া (Assamese)", "as", "Assamese", "Bengali", false), new QH0(80, "ne", "नेपाली (Nepali)", "ne-NP", "Nepali", "Devanagari", false), new QH0(80, "ta", "தமிழ் (Tamil)", "ta-IN", "Tamil", "Tamil", false), new QH0(80, "te", "తెలుగు (Telugu)", "te-IN", "Telugu", "Telugu", false), new QH0(80, "mr", "मराठी (Marathi)", "mr-IN", "Marathi", "Devanagari", false), new QH0(80, "gu", "ગુજરાતી (Gujarati)", "gu-IN", "Gujarati", "Gujarati", false), new QH0(80, "kn", "ಕನ್ನಡ (Kannada)", "kn-IN", "Kannada", "Kannada", false), new QH0(80, "ml", "മലയാളം (Malayalam)", "ml-IN", "Malayalam", "Malayalam", false), new QH0(80, "or", "ଓଡ଼ିଆ (Odia)", "or-IN", "Odia", "Odia", false), new QH0(80, "fa", "فارسی (Persian)", "fa-IR", "Persian", "Arabic", false), new QH0(80, "fa_af", "دری (Dari — Afghanistan)", "fa-AF", "Dari", "Arabic", false), new QH0("ur", "اردو (Urdu)", (String) null, "Urdu", "Arabic", "ur-PK", true));
        T0 = AbstractC6820pM.i(new C5911ly1("male", "Male"), new C5911ly1("female", "Female"));
        U0 = new AtomicBoolean(false);
        V0 = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    }

    public S72(Context context) {
        this.a = context;
        if (U0.compareAndSet(false, true)) {
            AbstractC5030if3.f(V0, null, 0, new C3542d62(context.getApplicationContext(), null), 3);
        }
        this.b = new C3208br2(new C4956iO1(this, 9));
        this.c = Collections.synchronizedSet(new HashSet());
        this.e = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.f = new C0636Gc1(((InterfaceC6324nW) C3809e62.a(g, context).P).d(), this, 2);
    }

    public static final String c(String str, JSONObject jSONObject) {
        return AbstractC5868ln2.s0(jSONObject.optString(str, "")).toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(InterfaceC4174fU interfaceC4174fU) {
        C9166y62 c9166y62;
        if (interfaceC4174fU instanceof C9166y62) {
            c9166y62 = (C9166y62) interfaceC4174fU;
            int i2 = c9166y62.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9166y62.T = i2 - Integer.MIN_VALUE;
            } else {
                c9166y62 = new C9166y62(this, interfaceC4174fU);
            }
        } else {
            c9166y62 = new C9166y62(this, interfaceC4174fU);
        }
        Object objD = c9166y62.R;
        XU xu = XU.O;
        int i3 = c9166y62.T;
        if (i3 == 0) {
            Gg3.i(objD);
            InterfaceC9308ye0 interfaceC9308ye0D = ((InterfaceC6324nW) C3809e62.a(g, this.a).P).d();
            c9166y62.T = 1;
            objD = AbstractC7301r83.d(interfaceC9308ye0D, c9166y62);
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objD);
        }
        C3179bk1 c3179bk1 = (C3179bk1) objD;
        Integer num = (Integer) c3179bk1.c(a0);
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = (Integer) c3179bk1.c(b0);
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Integer num3 = (Integer) c3179bk1.c(c0);
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        String str = (String) c3179bk1.c(e0);
        if (str == null) {
            str = "https://getmaya.online/android";
        }
        String str2 = str;
        Integer num4 = (Integer) c3179bk1.c(d0);
        return new C4077f62(iIntValue, iIntValue2, iIntValue3, num4 != null ? num4.intValue() : 0, str2);
    }

    public final void B() {
        if (this.d) {
            return;
        }
        AbstractC5030if3.f(this.e, null, 0, new C9434z62(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(InterfaceC4174fU interfaceC4174fU) {
        A62 a62;
        C5230jQ1 c5230jQ1;
        if (interfaceC4174fU instanceof A62) {
            a62 = (A62) interfaceC4174fU;
            int i2 = a62.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a62.U = i2 - Integer.MIN_VALUE;
            } else {
                a62 = new A62(this, interfaceC4174fU);
            }
        } else {
            a62 = new A62(this, interfaceC4174fU);
        }
        Object obj = a62.S;
        XU xu = XU.O;
        int i3 = a62.U;
        if (i3 == 0) {
            Gg3.i(obj);
            long epochDay = LocalDate.now().toEpochDay();
            C5230jQ1 c5230jQ2 = new C5230jQ1();
            c5230jQ2.O = 1;
            C1563Pa1 c1563Pa1A = C3809e62.a(g, this.a);
            B62 b62 = new B62(c5230jQ2, epochDay, null);
            a62.R = c5230jQ2;
            a62.U = 1;
            if (Ue3.b(c1563Pa1A, b62, a62) == xu) {
                return xu;
            }
            c5230jQ1 = c5230jQ2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5230jQ1 = a62.R;
            Gg3.i(obj);
        }
        return new Integer(c5230jQ1.O);
    }

    public final String D(String str) {
        try {
            return l().getString(str, null);
        } catch (Exception e) {
            X(str, e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(int i2, int i3, InterfaceC4174fU interfaceC4174fU) {
        C62 c62;
        if (interfaceC4174fU instanceof C62) {
            c62 = (C62) interfaceC4174fU;
            int i4 = c62.T;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c62.T = i4 - Integer.MIN_VALUE;
            } else {
                c62 = new C62(this, interfaceC4174fU);
            }
        } else {
            c62 = new C62(this, interfaceC4174fU);
        }
        Object obj = c62.R;
        XU xu = XU.O;
        int i5 = c62.T;
        if (i5 == 0) {
            Gg3.i(obj);
            C3809e62 c3809e62 = g;
            c3809e62.getClass();
            if (1900 > i2 || i2 > i3 || i3 - i2 < 18) {
                return Boolean.FALSE;
            }
            C1563Pa1 c1563Pa1A = C3809e62.a(c3809e62, this.a);
            D62 d62 = new D62(2, null);
            c62.T = 1;
            if (Ue3.b(c1563Pa1A, d62, c62) == xu) {
                return xu;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return Boolean.TRUE;
    }

    public final boolean F(String str, String str2) {
        boolean zCommit = l().edit().putString("agentic_llm_key_wrapped", str).putString("agentic_llm_key_hint", str2).remove("agentic_llm_api_key").commit();
        if (zCommit) {
            K7.d.a();
        }
        return zCommit;
    }

    public final void G(String str) {
        SharedPreferences.Editor editorEdit = l().edit();
        g.getClass();
        editorEdit.putString("gemini_api_key", C3809e62.h(str)).apply();
        B();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(String str, InterfaceC4174fU interfaceC4174fU) {
        G62 g62;
        S72 s72;
        if (interfaceC4174fU instanceof G62) {
            g62 = (G62) interfaceC4174fU;
            int i2 = g62.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g62.U = i2 - Integer.MIN_VALUE;
            } else {
                g62 = new G62(this, interfaceC4174fU);
            }
        } else {
            g62 = new G62(this, interfaceC4174fU);
        }
        Object obj = g62.S;
        XU xu = XU.O;
        int i3 = g62.U;
        if (i3 == 0) {
            Gg3.i(obj);
            C1563Pa1 c1563Pa1A = C3809e62.a(g, this.a);
            H62 h62 = new H62(str, null);
            g62.R = this;
            g62.U = 1;
            if (Ue3.b(c1563Pa1A, h62, g62) == xu) {
                return xu;
            }
            s72 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s72 = g62.R;
            Gg3.i(obj);
        }
        s72.B();
        return UG2.a;
    }

    public final Object I(boolean z2, InterfaceC4174fU interfaceC4174fU) {
        return Ue3.b(C3809e62.a(g, this.a), new W62(z2, null), interfaceC4174fU);
    }

    public final Object J(boolean z2, InterfaceC4174fU interfaceC4174fU) {
        return Ue3.b(C3809e62.a(g, this.a), new C2744a72(z2, null), interfaceC4174fU);
    }

    public final Object K(boolean z2, InterfaceC4174fU interfaceC4174fU) {
        return Ue3.b(C3809e62.a(g, this.a), new C3814e72(z2, null), interfaceC4174fU);
    }

    public final Object L(FC0 fc0, InterfaceC4174fU interfaceC4174fU) {
        return Ue3.b(C3809e62.a(g, this.a), new C4082f72(fc0, null), interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M(String str, InterfaceC4174fU interfaceC4174fU) {
        C4350g72 c4350g72;
        S72 s72;
        if (interfaceC4174fU instanceof C4350g72) {
            c4350g72 = (C4350g72) interfaceC4174fU;
            int i2 = c4350g72.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4350g72.V = i2 - Integer.MIN_VALUE;
            } else {
                c4350g72 = new C4350g72(this, interfaceC4174fU);
            }
        } else {
            c4350g72 = new C4350g72(this, interfaceC4174fU);
        }
        Object objB = c4350g72.T;
        XU xu = XU.O;
        int i3 = c4350g72.V;
        if (i3 == 0) {
            Gg3.i(objB);
            C1563Pa1 c1563Pa1A = C3809e62.a(g, this.a);
            C4618h72 c4618h72 = new C4618h72(str, null);
            c4350g72.R = this;
            c4350g72.S = str;
            c4350g72.V = 1;
            objB = Ue3.b(c1563Pa1A, c4618h72, c4350g72);
            if (objB == xu) {
                return xu;
            }
            s72 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c4350g72.S;
            s72 = c4350g72.R;
            Gg3.i(objB);
        }
        Object obj = BG2.a;
        Context context = s72.a;
        synchronized (BG2.a) {
            try {
                BG2.g(context).edit().putString("conversation_language", str).apply();
            } catch (Throwable unused) {
            }
            BG2.c = true;
            BG2.b = true;
            C2544Yl2 c2544Yl2 = BG2.d;
            Object obj2 = BG2.a;
            EnumC8942xG2 enumC8942xG2H = BG2.h(BG2.a(context), str);
            c2544Yl2.getClass();
            c2544Yl2.j(null, enumC8942xG2H);
        }
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(String str, long j2, InterfaceC4174fU interfaceC4174fU) {
        C4886i72 c4886i72;
        S72 s72;
        if (interfaceC4174fU instanceof C4886i72) {
            c4886i72 = (C4886i72) interfaceC4174fU;
            int i2 = c4886i72.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4886i72.W = i2 - Integer.MIN_VALUE;
            } else {
                c4886i72 = new C4886i72(this, interfaceC4174fU);
            }
        } else {
            c4886i72 = new C4886i72(this, interfaceC4174fU);
        }
        Object obj = c4886i72.U;
        XU xu = XU.O;
        int i3 = c4886i72.W;
        if (i3 == 0) {
            Gg3.i(obj);
            C1563Pa1 c1563Pa1A = C3809e62.a(g, this.a);
            C5152j72 c5152j72 = new C5152j72(str, j2, null);
            c4886i72.R = this;
            c4886i72.S = str;
            c4886i72.T = j2;
            c4886i72.W = 1;
            if (Ue3.b(c1563Pa1A, c5152j72, c4886i72) == xu) {
                return xu;
            }
            s72 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = c4886i72.T;
            str = c4886i72.S;
            s72 = c4886i72.R;
            Gg3.i(obj);
        }
        List list = K82.a;
        K82.a(s72.a, "license_key", str);
        Context context = s72.a;
        Long l2 = new Long(j2);
        try {
            SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("maya_settings_shadow", 0).edit();
            editorEdit.putLong("license_last_verified", l2.longValue());
            editorEdit.apply();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O(boolean z2, InterfaceC4174fU interfaceC4174fU) {
        C5420k72 c5420k72;
        S72 s72;
        if (interfaceC4174fU instanceof C5420k72) {
            c5420k72 = (C5420k72) interfaceC4174fU;
            int i2 = c5420k72.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5420k72.V = i2 - Integer.MIN_VALUE;
            } else {
                c5420k72 = new C5420k72(this, interfaceC4174fU);
            }
        } else {
            c5420k72 = new C5420k72(this, interfaceC4174fU);
        }
        Object obj = c5420k72.T;
        XU xu = XU.O;
        int i3 = c5420k72.V;
        if (i3 == 0) {
            Gg3.i(obj);
            C1563Pa1 c1563Pa1A = C3809e62.a(g, this.a);
            C5688l72 c5688l72 = new C5688l72(z2, null);
            c5420k72.R = this;
            c5420k72.S = z2;
            c5420k72.V = 1;
            if (Ue3.b(c1563Pa1A, c5688l72, c5420k72) == xu) {
                return xu;
            }
            s72 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = c5420k72.S;
            s72 = c5420k72.R;
            Gg3.i(obj);
        }
        C6630oe1 c6630oe1F = C6630oe1.r.f(s72.a);
        c6630oe1F.k = z2;
        c6630oe1F.l = false;
        c6630oe1F.o = 0;
        return UG2.a;
    }

    public final Object P(boolean z2, InterfaceC4174fU interfaceC4174fU) {
        return Ue3.b(C3809e62.a(g, this.a), new C7831t72(z2, null), interfaceC4174fU);
    }

    public final Object Q(boolean z2, InterfaceC4174fU interfaceC4174fU) {
        return Ue3.b(C3809e62.a(g, this.a), new C72(z2, null), interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object R(String str, InterfaceC4174fU interfaceC4174fU) {
        E72 e72;
        String strI;
        S72 s72;
        if (interfaceC4174fU instanceof E72) {
            e72 = (E72) interfaceC4174fU;
            int i2 = e72.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e72.V = i2 - Integer.MIN_VALUE;
            } else {
                e72 = new E72(this, interfaceC4174fU);
            }
        } else {
            e72 = new E72(this, interfaceC4174fU);
        }
        Object obj = e72.T;
        XU xu = XU.O;
        int i3 = e72.V;
        if (i3 == 0) {
            Gg3.i(obj);
            C3809e62 c3809e62 = g;
            c3809e62.getClass();
            strI = C3809e62.i(str);
            C1563Pa1 c1563Pa1A = C3809e62.a(c3809e62, this.a);
            F72 f72 = new F72(strI, null);
            e72.R = this;
            e72.S = strI;
            e72.V = 1;
            if (Ue3.b(c1563Pa1A, f72, e72) == xu) {
                return xu;
            }
            s72 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strI = e72.S;
            s72 = e72.R;
            Gg3.i(obj);
        }
        List list = K82.a;
        K82.a(s72.a, "user_gender", strI);
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object S(String str, InterfaceC4174fU interfaceC4174fU) {
        G72 g72;
        String str2;
        S72 s72;
        if (interfaceC4174fU instanceof G72) {
            g72 = (G72) interfaceC4174fU;
            int i2 = g72.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g72.V = i2 - Integer.MIN_VALUE;
            } else {
                g72 = new G72(this, interfaceC4174fU);
            }
        } else {
            g72 = new G72(this, interfaceC4174fU);
        }
        Object obj = g72.T;
        XU xu = XU.O;
        int i3 = g72.V;
        if (i3 == 0) {
            Gg3.i(obj);
            ZI2 zi2A = AbstractC2795aJ2.a(str, AbstractC6822pM1.a("ownerMode"));
            if (zi2A instanceof XI2) {
                str2 = ((XI2) zi2A).a;
            } else {
                if (!zi2A.equals(YI2.a)) {
                    throw new C6288nN();
                }
                str2 = "";
            }
            C1563Pa1 c1563Pa1A = C3809e62.a(g, this.a);
            H72 h72 = new H72(str2, null);
            g72.R = this;
            g72.S = str2;
            g72.V = 1;
            if (Ue3.b(c1563Pa1A, h72, g72) == xu) {
                return xu;
            }
            s72 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = g72.S;
            s72 = g72.R;
            Gg3.i(obj);
        }
        List list = K82.a;
        K82.a(s72.a, "user_name", str2);
        s72.B();
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object T(String str, InterfaceC4174fU interfaceC4174fU) {
        I72 i72;
        String strP0;
        S72 s72;
        if (interfaceC4174fU instanceof I72) {
            i72 = (I72) interfaceC4174fU;
            int i2 = i72.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                i72.V = i2 - Integer.MIN_VALUE;
            } else {
                i72 = new I72(this, interfaceC4174fU);
            }
        } else {
            i72 = new I72(this, interfaceC4174fU);
        }
        Object obj = i72.T;
        XU xu = XU.O;
        int i3 = i72.V;
        if (i3 == 0) {
            Gg3.i(obj);
            strP0 = AbstractC5868ln2.p0(24, AbstractC5868ln2.s0(str).toString());
            C1563Pa1 c1563Pa1A = C3809e62.a(g, this.a);
            J72 j72 = new J72(strP0, null);
            i72.R = this;
            i72.S = strP0;
            i72.V = 1;
            if (Ue3.b(c1563Pa1A, j72, i72) == xu) {
                return xu;
            }
            s72 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strP0 = i72.S;
            s72 = i72.R;
            Gg3.i(obj);
        }
        List list = K82.a;
        K82.a(s72.a, "user_phone", strP0);
        return UG2.a;
    }

    public final Object U(String str, InterfaceC4174fU interfaceC4174fU) {
        return Ue3.b(C3809e62.a(g, this.a), new K72(str, null), interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object V(String str, InterfaceC4174fU interfaceC4174fU) {
        N72 n72;
        S72 s72;
        if (interfaceC4174fU instanceof N72) {
            n72 = (N72) interfaceC4174fU;
            int i2 = n72.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n72.U = i2 - Integer.MIN_VALUE;
            } else {
                n72 = new N72(this, interfaceC4174fU);
            }
        } else {
            n72 = new N72(this, interfaceC4174fU);
        }
        Object obj = n72.S;
        XU xu = XU.O;
        int i3 = n72.U;
        if (i3 == 0) {
            Gg3.i(obj);
            C1563Pa1 c1563Pa1A = C3809e62.a(g, this.a);
            O72 o72 = new O72(str, null);
            n72.R = this;
            n72.U = 1;
            if (Ue3.b(c1563Pa1A, o72, n72) == xu) {
                return xu;
            }
            s72 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s72 = n72.R;
            Gg3.i(obj);
        }
        s72.B();
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object W(InterfaceC4174fU interfaceC4174fU) {
        P72 p72;
        if (interfaceC4174fU instanceof P72) {
            p72 = (P72) interfaceC4174fU;
            int i2 = p72.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p72.T = i2 - Integer.MIN_VALUE;
            } else {
                p72 = new P72(this, interfaceC4174fU);
            }
        } else {
            p72 = new P72(this, interfaceC4174fU);
        }
        Object objD = p72.R;
        XU xu = XU.O;
        int i3 = p72.T;
        if (i3 == 0) {
            Gg3.i(objD);
            InterfaceC9308ye0 interfaceC9308ye0D = ((InterfaceC6324nW) C3809e62.a(g, this.a).P).d();
            p72.T = 1;
            objD = AbstractC7301r83.d(interfaceC9308ye0D, p72);
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objD);
        }
        Boolean bool = (Boolean) ((C3179bk1) objD).c(P);
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    public final void X(String str, Exception exc) {
        if (this.c.add(str)) {
            try {
                File file = AbstractC3806e6.a;
                String strP0 = AbstractC5868ln2.p0(24, str);
                String simpleName = exc.getClass().getSimpleName();
                String message = exc.getMessage();
                AbstractC3806e6.c("SETTINGS secure value unreadable key=" + strP0 + " " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(60, message) : null));
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(long j2, long j3, InterfaceC4174fU interfaceC4174fU) {
        C4345g62 c4345g62;
        S72 s72;
        long j4;
        long j5;
        if (interfaceC4174fU instanceof C4345g62) {
            c4345g62 = (C4345g62) interfaceC4174fU;
            int i2 = c4345g62.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4345g62.W = i2 - Integer.MIN_VALUE;
            } else {
                c4345g62 = new C4345g62(this, interfaceC4174fU);
            }
        } else {
            c4345g62 = new C4345g62(this, interfaceC4174fU);
        }
        Object objD = c4345g62.U;
        XU xu = XU.O;
        int i3 = c4345g62.W;
        UG2 ug2 = UG2.a;
        int i4 = 1;
        C3809e62 c3809e62 = g;
        if (i3 != 0) {
            if (i3 == 1) {
                j4 = c4345g62.T;
                j5 = c4345g62.S;
                s72 = c4345g62.R;
                Gg3.i(objD);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objD);
            }
        }
        Gg3.i(objD);
        InterfaceC9308ye0 interfaceC9308ye0D = ((InterfaceC6324nW) C3809e62.a(c3809e62, this.a).P).d();
        c4345g62.R = this;
        c4345g62.S = j2;
        c4345g62.T = j3;
        c4345g62.W = 1;
        objD = AbstractC7301r83.d(interfaceC9308ye0D, c4345g62);
        if (objD == xu) {
            return xu;
        }
        s72 = this;
        j4 = j3;
        j5 = j2;
        C3179bk1 c3179bk1 = (C3179bk1) objD;
        boolean zB = AbstractC2894ag3.b(c3179bk1.c(D), Boolean.TRUE);
        boolean z2 = c3179bk1.c(s) != null;
        if (zB) {
            i4 = 3;
        } else if (z2) {
            i4 = 2;
        } else if (j5 <= 0 || j4 <= 0) {
            i4 = 3;
        } else if (j5 != j4) {
            i4 = 2;
        }
        if (i4 == 3) {
            return ug2;
        }
        C1563Pa1 c1563Pa1A = C3809e62.a(c3809e62, s72.a);
        C4613h62 c4613h62 = new C4613h62(i4, null);
        c4345g62.R = null;
        c4345g62.W = 2;
        return Ue3.b(c1563Pa1A, c4613h62, c4345g62) == xu ? xu : ug2;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0179 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #1 {all -> 0x0049, blocks: (B:21:0x0044, B:60:0x016c, B:62:0x0179, B:26:0x0051, B:55:0x0153, B:57:0x015f), top: B:75:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0185 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x018d A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:66:0x0187, B:68:0x018d), top: B:73:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [S72] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [S72] */
    /* JADX WARN: Type inference failed for: r1v9, types: [S72] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v21, types: [S72] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    public final Object b(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4881i62 c4881i62;
        ?? r1;
        S72 s72;
        String strC;
        if (interfaceC4174fU instanceof C4881i62) {
            c4881i62 = (C4881i62) interfaceC4174fU;
            int i2 = c4881i62.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4881i62.V = i2 - Integer.MIN_VALUE;
            } else {
                c4881i62 = new C4881i62(this, interfaceC4174fU);
            }
        } else {
            c4881i62 = new C4881i62(this, interfaceC4174fU);
        }
        Object obj = c4881i62.T;
        XU xu = XU.O;
        ?? r3 = c4881i62.V;
        try {
            if (r3 == 0) {
                Gg3.i(obj);
                this.d = true;
                try {
                    String strC2 = c("geminiKey", jSONObject);
                    if (strC2.length() > 0) {
                        G(strC2);
                    }
                    String strC3 = c("fallbackGeminiKey", jSONObject);
                    if (strC3.length() > 0) {
                        SharedPreferences.Editor editorEdit = l().edit();
                        g.getClass();
                        editorEdit.putString("gemini_api_key_issued", C3809e62.h(strC3)).apply();
                    }
                    String strC4 = c("youtubeKey", jSONObject);
                    if (strC4.length() > 0) {
                        SharedPreferences.Editor editorEdit2 = l().edit();
                        g.getClass();
                        editorEdit2.putString("youtube_api_key", C3809e62.h(strC4)).apply();
                        B();
                    }
                    String strC5 = c("groqKey", jSONObject);
                    if (strC5.length() > 0) {
                        l().edit().putString("groq_api_key", AbstractC5868ln2.s0(strC5).toString()).apply();
                        B();
                    }
                    String strC6 = c("openrouterKey", jSONObject);
                    if (strC6.length() > 0) {
                        l().edit().putString("openrouter_api_key", AbstractC5868ln2.s0(strC6).toString()).apply();
                        B();
                    }
                    String strC7 = c("mapsKey", jSONObject);
                    if (strC7.length() > 0) {
                        l().edit().putString("maps_api_key", AbstractC5868ln2.s0(strC7).toString()).apply();
                        B();
                    }
                    String strC8 = c("userName", jSONObject);
                    if (strC8.length() > 0) {
                        c4881i62.R = this;
                        c4881i62.S = jSONObject;
                        c4881i62.V = 1;
                        if (S(strC8, c4881i62) == xu) {
                            return xu;
                        }
                    }
                    s72 = this;
                } catch (Throwable th) {
                    th = th;
                    r1 = this;
                    r1.d = false;
                    throw th;
                }
            } else {
                if (r3 != 1) {
                    if (r3 != 2) {
                        if (r3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        jSONObject = c4881i62.S;
                        r1 = c4881i62.R;
                        try {
                            Gg3.i(obj);
                            r1 = r1;
                            if (jSONObject.has("opsEnabled")) {
                                C8097u70 c8097u70Q = C8097u70.d.q(r1.a);
                                c8097u70Q.a.edit().putBoolean("server_enabled", jSONObject.optBoolean("opsEnabled", true)).apply();
                            }
                            r1.d = false;
                            return UG2.a;
                        } catch (Throwable th2) {
                            th = th2;
                            r1.d = false;
                            throw th;
                        }
                    }
                    jSONObject = c4881i62.S;
                    S72 s73 = c4881i62.R;
                    Gg3.i(obj);
                    r3 = s73;
                    strC = c("youtubeChannel", jSONObject);
                    if (strC.length() > 0) {
                        c4881i62.R = r3;
                        c4881i62.S = jSONObject;
                        c4881i62.V = 3;
                        if (r3.V(strC, c4881i62) == xu) {
                            return xu;
                        }
                    }
                    r1 = r3;
                    if (jSONObject.has("opsEnabled")) {
                        C8097u70 c8097u70Q2 = C8097u70.d.q(r1.a);
                        c8097u70Q2.a.edit().putBoolean("server_enabled", jSONObject.optBoolean("opsEnabled", true)).apply();
                    }
                    r1.d = false;
                    return UG2.a;
                }
                jSONObject = c4881i62.S;
                S72 s74 = c4881i62.R;
                Gg3.i(obj);
                s72 = s74;
            }
            String strC9 = c("assistantName", jSONObject);
            r3 = s72;
            if (strC9.length() > 0) {
                c4881i62.R = s72;
                c4881i62.S = jSONObject;
                c4881i62.V = 2;
                Object objH = s72.H(strC9, c4881i62);
                r3 = s72;
                if (objH == xu) {
                    return xu;
                }
            }
            strC = c("youtubeChannel", jSONObject);
            if (strC.length() > 0) {
                c4881i62.R = r3;
                c4881i62.S = jSONObject;
                c4881i62.V = 3;
                if (r3.V(strC, c4881i62) == xu) {
                    return xu;
                }
            }
            r1 = r3;
            if (jSONObject.has("opsEnabled")) {
                C8097u70 c8097u70Q3 = C8097u70.d.q(r1.a);
                c8097u70Q3.a.edit().putBoolean("server_enabled", jSONObject.optBoolean("opsEnabled", true)).apply();
            }
            r1.d = false;
            return UG2.a;
        } catch (Throwable th3) {
            th = th3;
            r1 = r3;
        }
    }

    public final ArrayList d() {
        Set set = C0265Cn2.h;
        List listN = p() ? n() : Collections.singletonList(new C0265Cn2((String) null, "Gemini (default)", "", "", "", "gemini", 65));
        C8933xE1 c8933xE1 = C8933xE1.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = this.a;
        C0265Cn2 c0265Cn2 = null;
        if (AbstractC8646w93.d(context)) {
            if (C8933xE1.d == null) {
                C8933xE1.d = context.getApplicationContext();
            }
            if (!C8933xE1.h().l(jCurrentTimeMillis)) {
                c0265Cn2 = new C0265Cn2("maya-agentic-plan", "MAYA Agentic Plan", "", "", "deepseek-flash", "maya", 64);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (!((C0265Cn2) obj).c()) {
                arrayList.add(obj);
            }
        }
        return c0265Cn2 != null ? AbstractC6552oM.c0(arrayList, Collections.singletonList(c0265Cn2)) : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(InterfaceC4174fU interfaceC4174fU) {
        C5683l62 c5683l62;
        if (interfaceC4174fU instanceof C5683l62) {
            c5683l62 = (C5683l62) interfaceC4174fU;
            int i2 = c5683l62.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5683l62.T = i2 - Integer.MIN_VALUE;
            } else {
                c5683l62 = new C5683l62(this, interfaceC4174fU);
            }
        } else {
            c5683l62 = new C5683l62(this, interfaceC4174fU);
        }
        Object objD = c5683l62.R;
        XU xu = XU.O;
        int i3 = c5683l62.T;
        if (i3 == 0) {
            Gg3.i(objD);
            InterfaceC9308ye0 interfaceC9308ye0D = ((InterfaceC6324nW) C3809e62.a(g, this.a).P).d();
            c5683l62.T = 1;
            objD = AbstractC7301r83.d(interfaceC9308ye0D, c5683l62);
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objD);
        }
        Long l2 = (Long) ((C3179bk1) objD).c(V);
        return new Long(l2 != null ? l2.longValue() : 0L);
    }

    public final String f() {
        String strD = D("gemini_api_key");
        if (strD == null) {
            strD = "";
        }
        g.getClass();
        String strH = C3809e62.h(strD);
        if (strH.length() > 0) {
            return strH;
        }
        String strD2 = D("gemini_api_key_issued");
        if (strD2 == null) {
            strD2 = "";
        }
        String strH2 = C3809e62.h(strD2);
        return (strH2.length() <= 0 || !u()) ? "" : strH2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU) {
        C6219n62 c6219n62;
        if (interfaceC4174fU instanceof C6219n62) {
            c6219n62 = (C6219n62) interfaceC4174fU;
            int i2 = c6219n62.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6219n62.T = i2 - Integer.MIN_VALUE;
            } else {
                c6219n62 = new C6219n62(this, interfaceC4174fU);
            }
        } else {
            c6219n62 = new C6219n62(this, interfaceC4174fU);
        }
        Object objD = c6219n62.R;
        XU xu = XU.O;
        int i3 = c6219n62.T;
        if (i3 == 0) {
            Gg3.i(objD);
            c6219n62.T = 1;
            objD = AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(g, this.a).P).d(), 11), c6219n62);
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objD);
        }
        C5911ly1 c5911ly1 = (C5911ly1) objD;
        String str = (String) c5911ly1.O;
        long jLongValue = ((Number) c5911ly1.P).longValue();
        if (!AbstractC2894ag3.b(str, LocalDate.now().toString())) {
            jLongValue = 0;
        }
        return new Long(AbstractC9316yf3.c(600000 - jLongValue, 0L));
    }

    public final String h() {
        String strD = D("groq_api_key");
        String string = strD != null ? AbstractC5868ln2.s0(strD).toString() : null;
        return string == null ? "" : string;
    }

    public final ArrayList i() {
        String strD = D("image_providers_json");
        if (strD == null) {
            strD = "";
        }
        List list = Q50.O;
        try {
            if (!AbstractC8011tn2.o(strD)) {
                JSONArray jSONArray = new JSONArray(strD);
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObject = jSONArray.getJSONObject(it.a());
                    arrayList.add(new C0615Fx0(jSONObject.optString("id", UUID.randomUUID().toString()), jSONObject.optString("tag"), jSONObject.optString("kind", "openai"), jSONObject.optString("baseUrl"), jSONObject.optString("apiKey"), jSONObject.optString("model"), jSONObject.optBoolean("enabled", true)));
                }
                list = arrayList;
            }
        } catch (Exception unused) {
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC2894ag3.b(((C0615Fx0) obj).c, "pollinations")) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final Object j(InterfaceC4174fU interfaceC4174fU) {
        return AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(g, this.a).P).d(), 12), interfaceC4174fU);
    }

    public final String k() {
        String strD = D("openrouter_api_key");
        String string = strD != null ? AbstractC5868ln2.s0(strD).toString() : null;
        return string == null ? "" : string;
    }

    public final SharedPreferences l() {
        return (SharedPreferences) this.b.getValue();
    }

    public final Object m(AbstractC4710hU abstractC4710hU) {
        return AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(g, this.a).P).d(), 14), abstractC4710hU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [Q50] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection, java.util.List] */
    public final List n() {
        Set set = C0265Cn2.h;
        String strD = D("subagent_keys_json");
        if (strD == null) {
            strD = "";
        }
        boolean zO = AbstractC8011tn2.o(strD);
        ?? arrayList = Q50.O;
        if (!zO) {
            try {
                JSONArray jSONArray = new JSONArray(strD);
                arrayList = new ArrayList(jSONArray.length());
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null) {
                        try {
                            arrayList.add(A63.e(jSONObjectOptJSONObject));
                        } catch (Exception unused) {
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        C3348cO0 c3348cO0 = new C3348cO0();
        String strH = h();
        String str = AbstractC8011tn2.o(strH) ^ true ? strH : null;
        if (str != null) {
            c3348cO0.add(new C0265Cn2((String) null, "Groq", "https://api.groq.com/openai/v1", str, "openai/gpt-oss-120b", (String) null, 97));
        }
        String strK = k();
        String str2 = AbstractC8011tn2.o(strK) ^ true ? strK : null;
        if (str2 != null) {
            c3348cO0.add(new C0265Cn2((String) null, "OpenRouter", "https://openrouter.ai/api/v1", str2, "meta-llama/llama-3.3-70b-instruct", (String) null, 97));
        }
        c3348cO0.add(new C0265Cn2((String) null, "Gemini (default)", "", "", "", "gemini", 65));
        return AbstractC6820pM.c(c3348cO0);
    }

    public final EnumC0577Fn2 o() {
        Object next;
        C6718oz0 c6718oz0 = EnumC0577Fn2.P;
        String strD = D("subagent_spread");
        c6718oz0.getClass();
        Iterator it = EnumC0577Fn2.T.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((EnumC0577Fn2) next).O, strD));
        EnumC0577Fn2 enumC0577Fn2 = (EnumC0577Fn2) next;
        return enumC0577Fn2 == null ? EnumC0577Fn2.Q : enumC0577Fn2;
    }

    public final boolean p() {
        try {
            return l().getBoolean("subagent_use_custom", false);
        } catch (Exception e) {
            X("subagent_use_custom", e);
            return false;
        }
    }

    public final String q() {
        String strD = D("gemini_api_key");
        return strD == null ? "" : strD;
    }

    public final boolean r() {
        String strD = D("agentic_llm_key_wrapped");
        if (strD == null) {
            strD = "";
        }
        if (strD.length() <= 0) {
            String strD2 = D("agentic_llm_api_key");
            if ((strD2 != null ? strD2 : "").length() <= 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean s() {
        String strD = D("gemini_api_key");
        if (strD == null) {
            strD = "";
        }
        if (strD.length() <= 0) {
            String strD2 = D("gemini_api_key_hint");
            if ((strD2 != null ? strD2 : "").length() <= 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean t() {
        String strD = D("gemini_api_key_issued");
        if (strD == null) {
            strD = "";
        }
        g.getClass();
        return C3809e62.h(strD).length() > 0 && !u();
    }

    public final boolean u() {
        long j2;
        long j3;
        C5911ly1 c5911ly1;
        int[] iArr = C4103fC0.a;
        long jA = C4103fC0.a(this.a);
        if (jA == 0) {
            c5911ly1 = new C5911ly1(0L, 0L);
        } else {
            try {
                j2 = l().getLong("attested_contact_at", 0L);
            } catch (Exception e) {
                X("attested_contact_at", e);
                j2 = 0;
            }
            if (j2 == 0) {
                c5911ly1 = new C5911ly1(0L, 0L);
            } else {
                Long lValueOf = Long.valueOf(j2 ^ jA);
                try {
                    j3 = l().getLong("attested_contact_elapsed", 0L);
                } catch (Exception e2) {
                    X("attested_contact_elapsed", e2);
                    j3 = 0;
                }
                c5911ly1 = new C5911ly1(lValueOf, Long.valueOf(jA ^ j3));
            }
        }
        long jLongValue = ((Number) c5911ly1.O).longValue();
        long jLongValue2 = ((Number) c5911ly1.P).longValue();
        if (jLongValue <= 0) {
            w();
            return true;
        }
        SecureRandom secureRandom = YM0.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jLongValue <= 0 || jLongValue > 120000 + jCurrentTimeMillis) {
            return false;
        }
        long j4 = jElapsedRealtime - jLongValue2;
        return Math.max((j4 > 0L ? 1 : (j4 == 0L ? 0 : -1)) >= 0 ? jLongValue + j4 : Long.MIN_VALUE, jCurrentTimeMillis) < 604800000 + jLongValue;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(InterfaceC4174fU interfaceC4174fU) {
        C7826t62 c7826t62;
        if (interfaceC4174fU instanceof C7826t62) {
            c7826t62 = (C7826t62) interfaceC4174fU;
            int i2 = c7826t62.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7826t62.T = i2 - Integer.MIN_VALUE;
            } else {
                c7826t62 = new C7826t62(this, interfaceC4174fU);
            }
        } else {
            c7826t62 = new C7826t62(this, interfaceC4174fU);
        }
        Object objD = c7826t62.R;
        XU xu = XU.O;
        int i3 = c7826t62.T;
        if (i3 == 0) {
            Gg3.i(objD);
            InterfaceC9308ye0 interfaceC9308ye0D = ((InterfaceC6324nW) C3809e62.a(g, this.a).P).d();
            c7826t62.T = 1;
            objD = AbstractC7301r83.d(interfaceC9308ye0D, c7826t62);
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objD);
        }
        String str = (String) ((C3179bk1) objD).c(u0);
        return str == null ? "hinglish" : str;
    }

    public final void w() {
        int[] iArr = C4103fC0.a;
        long jA = C4103fC0.a(this.a);
        if (jA == 0) {
            return;
        }
        l().edit().putLong("attested_contact_at", System.currentTimeMillis() ^ jA).putLong("attested_contact_elapsed", jA ^ SystemClock.elapsedRealtime()).apply();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(InterfaceC4174fU interfaceC4174fU) {
        C8094u62 c8094u62;
        S72 s72;
        if (interfaceC4174fU instanceof C8094u62) {
            c8094u62 = (C8094u62) interfaceC4174fU;
            int i2 = c8094u62.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8094u62.U = i2 - Integer.MIN_VALUE;
            } else {
                c8094u62 = new C8094u62(this, interfaceC4174fU);
            }
        } else {
            c8094u62 = new C8094u62(this, interfaceC4174fU);
        }
        Object objD = c8094u62.S;
        XU xu = XU.O;
        int i3 = c8094u62.U;
        UG2 ug2 = UG2.a;
        C3809e62 c3809e62 = g;
        if (i3 != 0) {
            if (i3 == 1) {
                s72 = c8094u62.R;
                Gg3.i(objD);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objD);
            }
        }
        Gg3.i(objD);
        InterfaceC9308ye0 interfaceC9308ye0D = ((InterfaceC6324nW) C3809e62.a(c3809e62, this.a).P).d();
        c8094u62.R = this;
        c8094u62.U = 1;
        objD = AbstractC7301r83.d(interfaceC9308ye0D, c8094u62);
        if (objD == xu) {
            return xu;
        }
        s72 = this;
        C3179bk1 c3179bk1 = (C3179bk1) objD;
        Integer num = (Integer) c3179bk1.c(t);
        if ((num != null ? num.intValue() : 0) <= 0) {
            return ug2;
        }
        Long l2 = (Long) c3179bk1.c(w);
        boolean z2 = (l2 != null ? l2.longValue() : 0L) > 0;
        C1563Pa1 c1563Pa1A = C3809e62.a(c3809e62, s72.a);
        C8362v62 c8362v62 = new C8362v62(z2, null);
        c8094u62.R = null;
        c8094u62.U = 2;
        return Ue3.b(c1563Pa1A, c8362v62, c8094u62) == xu ? xu : ug2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(InterfaceC4174fU interfaceC4174fU) {
        C8630w62 c8630w62;
        S72 s72;
        if (interfaceC4174fU instanceof C8630w62) {
            c8630w62 = (C8630w62) interfaceC4174fU;
            int i2 = c8630w62.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8630w62.U = i2 - Integer.MIN_VALUE;
            } else {
                c8630w62 = new C8630w62(this, interfaceC4174fU);
            }
        } else {
            c8630w62 = new C8630w62(this, interfaceC4174fU);
        }
        Object objD = c8630w62.S;
        XU xu = XU.O;
        int i3 = c8630w62.U;
        UG2 ug2 = UG2.a;
        C3809e62 c3809e62 = g;
        if (i3 != 0) {
            if (i3 == 1) {
                s72 = c8630w62.R;
                Gg3.i(objD);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objD);
            }
        }
        Gg3.i(objD);
        InterfaceC9308ye0 interfaceC9308ye0D = ((InterfaceC6324nW) C3809e62.a(c3809e62, this.a).P).d();
        c8630w62.R = this;
        c8630w62.U = 1;
        objD = AbstractC7301r83.d(interfaceC9308ye0D, c8630w62);
        if (objD == xu) {
            return xu;
        }
        s72 = this;
        if (AbstractC2894ag3.b(((C3179bk1) objD).c(C), Boolean.TRUE)) {
            return ug2;
        }
        C1563Pa1 c1563Pa1A = C3809e62.a(c3809e62, s72.a);
        C8898x62 c8898x62 = new C8898x62(2, null);
        c8630w62.R = null;
        c8630w62.U = 2;
        return Ue3.b(c1563Pa1A, c8898x62, c8630w62) == xu ? xu : ug2;
    }

    public final void z() {
        String strD = D("gemini_api_key");
        if (strD == null) {
            strD = "";
        }
        if (strD.length() == 0) {
            return;
        }
        l().edit().putString("gemini_api_key_hint", AbstractC5868ln2.q0(4, strD)).apply();
    }
}
