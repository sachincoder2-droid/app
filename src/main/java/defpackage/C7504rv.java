package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.SpeechRecognizer;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: rv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7504rv {
    public final Context a;
    public final AudioManager c;
    public volatile C2020Tk2 e;
    public volatile C2020Tk2 f;
    public SpeechRecognizer g;
    public volatile boolean h;
    public int i;
    public volatile boolean j;
    public InterfaceC0139Bi0 k;
    public volatile boolean l;
    public volatile boolean p;
    public volatile C4522gl2 r;
    public final RunnableC4559gv v;
    public final RunnableC4559gv w;
    public final RunnableC4559gv x;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final C3639dU d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public volatile int q = 90;
    public final CopyOnWriteArrayList s = new CopyOnWriteArrayList();
    public volatile String t = "";
    public volatile EnumC0714Gw u = EnumC0714Gw.Q;

    /* JADX WARN: Type inference failed for: r3v11, types: [gv] */
    /* JADX WARN: Type inference failed for: r3v12, types: [gv] */
    /* JADX WARN: Type inference failed for: r3v13, types: [gv] */
    public C7504rv(Context context) {
        this.a = context;
        this.c = (AudioManager) context.getSystemService("audio");
        final int i = 0;
        this.v = new Runnable(this) { // from class: gv
            public final /* synthetic */ C7504rv P;

            {
                this.P = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        C7504rv c7504rv = this.P;
                        if (!c7504rv.h) {
                            c7504rv.g();
                        }
                        break;
                    case 1:
                        EnumC4827hv enumC4827hv = EnumC4827hv.Q;
                        C7504rv c7504rv2 = this.P;
                        c7504rv2.b.post(new M7(8, c7504rv2, enumC4827hv));
                        break;
                    default:
                        C7504rv c7504rv3 = this.P;
                        if (!c7504rv3.h) {
                            c7504rv3.g();
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.w = new Runnable(this) { // from class: gv
            public final /* synthetic */ C7504rv P;

            {
                this.P = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        C7504rv c7504rv = this.P;
                        if (!c7504rv.h) {
                            c7504rv.g();
                        }
                        break;
                    case 1:
                        EnumC4827hv enumC4827hv = EnumC4827hv.Q;
                        C7504rv c7504rv2 = this.P;
                        c7504rv2.b.post(new M7(8, c7504rv2, enumC4827hv));
                        break;
                    default:
                        C7504rv c7504rv3 = this.P;
                        if (!c7504rv3.h) {
                            c7504rv3.g();
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.x = new Runnable(this) { // from class: gv
            public final /* synthetic */ C7504rv P;

            {
                this.P = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        C7504rv c7504rv = this.P;
                        if (!c7504rv.h) {
                            c7504rv.g();
                        }
                        break;
                    case 1:
                        EnumC4827hv enumC4827hv = EnumC4827hv.Q;
                        C7504rv c7504rv2 = this.P;
                        c7504rv2.b.post(new M7(8, c7504rv2, enumC4827hv));
                        break;
                    default:
                        C7504rv c7504rv3 = this.P;
                        if (!c7504rv3.h) {
                            c7504rv3.g();
                        }
                        break;
                }
            }
        };
    }

    public static final EnumC4827hv a(C7504rv c7504rv, Bundle bundle) {
        ArrayList<String> stringArrayList;
        c7504rv.getClass();
        if (bundle == null || (stringArrayList = bundle.getStringArrayList("results_recognition")) == null) {
            return null;
        }
        if (!stringArrayList.isEmpty()) {
            stringArrayList.toString();
        }
        for (String str : stringArrayList) {
            if (!Ff3.g(str, c7504rv.s)) {
                LinkedHashSet linkedHashSet = AbstractC1541Ov.a;
                C1437Nv c1437NvC = AbstractC1541Ov.c(str.toLowerCase(Locale.ROOT));
                EnumC4827hv enumC4827hv = c1437NvC.a;
                if (enumC4827hv != null) {
                    c7504rv.u = c1437NvC.b;
                    c7504rv.b.post(new M7(8, c7504rv, enumC4827hv));
                    return enumC4827hv;
                }
            }
        }
        return null;
    }

    public static final void b(C7504rv c7504rv) {
        int i;
        if (!c7504rv.h && (i = c7504rv.i) < 8) {
            c7504rv.i = i + 1;
            try {
                SpeechRecognizer speechRecognizer = c7504rv.g;
                if (speechRecognizer != null) {
                    speechRecognizer.destroy();
                }
            } catch (Throwable unused) {
            }
            c7504rv.g = null;
            c7504rv.b.postDelayed(c7504rv.x, 900L);
        }
    }

    public final void c(C5592kl2 c5592kl2, InterfaceC0035Ai0 interfaceC0035Ai0) {
        int i;
        int i2;
        int i3;
        int i4 = 1;
        boolean z = !AbstractC8011tn2.o(c5592kl2.a);
        CopyOnWriteArrayList copyOnWriteArrayList = this.s;
        if (z) {
            copyOnWriteArrayList.add(c5592kl2.a);
        }
        for (AD1 ad1 : c5592kl2.b) {
            StringBuilder sb = new StringBuilder();
            String str = ad1.a.c;
            int length = str.length();
            boolean z2 = false;
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt = str.charAt(i5);
                if (cCharAt == '{') {
                    z2 = true;
                } else if (cCharAt == '}') {
                    sb.append(' ');
                    z2 = false;
                } else if (!z2) {
                    sb.append(cCharAt);
                }
            }
            if (!AbstractC8011tn2.o(sb)) {
                copyOnWriteArrayList.add(sb.toString());
            }
        }
        if (!this.l) {
            this.l = true;
            try {
                this.m = this.c.getStreamVolume(2);
                if (this.p) {
                    int streamMaxVolume = this.c.getStreamMaxVolume(2);
                    i2 = (streamMaxVolume > 0 && (i3 = AbstractC9316yf3.i(this.q, 0, 100)) > 0) ? AbstractC9316yf3.i(Math.round((i3 * streamMaxVolume) / 100.0f), 1, streamMaxVolume) : 0;
                }
                int i6 = this.m;
                if (i2 > i6) {
                    i2 = i6;
                }
                this.o = i2;
                this.a.getApplicationContext().getSharedPreferences("maya_call_announcer", 0).edit().putInt("ducked_ring_volume", this.m).putInt("ducked_ring_target", i2).apply();
                if (i2 < this.m) {
                    this.c.setStreamVolume(2, i2, 0);
                }
            } catch (Exception unused) {
            }
            try {
                this.n = this.c.getStreamVolume(3);
                int streamMaxVolume2 = this.c.getStreamMaxVolume(3);
                AudioManager audioManager = this.c;
                int i7 = (streamMaxVolume2 > 0 && (i = AbstractC9316yf3.i(90, 0, 100)) > 0) ? AbstractC9316yf3.i(Math.round((i * streamMaxVolume2) / 100.0f), 1, streamMaxVolume2) : 0;
                if (i7 >= 1) {
                    i4 = i7;
                }
                audioManager.setStreamVolume(3, i4, 0);
            } catch (Exception unused2) {
            }
        }
        this.e = AbstractC5030if3.f(this.d, null, 0, new C5361jv(this, c5592kl2, interfaceC0035Ai0, null), 3);
    }

    public final Intent d() {
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        intent.putExtra("android.speech.extra.LANGUAGE", "hi-IN");
        intent.putExtra("android.speech.extra.LANGUAGE_PREFERENCE", "en-IN");
        intent.putExtra("android.speech.extra.MAX_RESULTS", 5);
        intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        intent.putExtra("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS", 4000);
        intent.putExtra("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS", 1500L);
        intent.putExtra("android.speech.extras.SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS", 1500L);
        intent.putExtra("calling_package", this.a.getPackageName());
        return intent;
    }

    public final void e() {
        int streamVolume;
        if (this.l) {
            this.l = false;
            if (this.m >= 0) {
                try {
                    streamVolume = this.c.getStreamVolume(2);
                } catch (Exception unused) {
                    streamVolume = this.o;
                }
                int i = this.o;
                if (i < 0 || streamVolume == i) {
                    try {
                        this.c.setStreamVolume(2, this.m, 0);
                    } catch (Exception unused2) {
                    }
                }
                this.m = -1;
            }
            this.o = -1;
            try {
                this.a.getApplicationContext().getSharedPreferences("maya_call_announcer", 0).edit().remove("ducked_ring_volume").remove("ducked_ring_target").apply();
            } catch (Exception unused3) {
            }
            int i2 = this.n;
            if (i2 >= 0) {
                try {
                    this.c.setStreamVolume(3, i2, 0);
                } catch (Exception unused4) {
                }
                this.n = -1;
            }
        }
    }

    public final void f() {
        C2020Tk2 c2020Tk2 = this.e;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.e = null;
        C2020Tk2 c2020Tk3 = this.f;
        if (c2020Tk3 != null) {
            c2020Tk3.g(null);
        }
        this.f = null;
        h();
    }

    public final void g() {
        try {
            SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(this.a);
            this.g = speechRecognizerCreateSpeechRecognizer;
            speechRecognizerCreateSpeechRecognizer.setRecognitionListener(new C6969pv(this));
            speechRecognizerCreateSpeechRecognizer.startListening(d());
        } catch (Exception unused) {
            this.b.post(new M7(8, this, EnumC4827hv.Q));
        }
    }

    public final void h() {
        C4522gl2 c4522gl2 = this.r;
        if (c4522gl2 != null) {
            c4522gl2.a();
        }
        this.r = null;
        try {
            SpeechRecognizer speechRecognizer = this.g;
            if (speechRecognizer != null) {
                speechRecognizer.destroy();
            }
        } catch (Exception unused) {
        }
        this.g = null;
        this.b.removeCallbacksAndMessages(null);
        e();
    }
}
