package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class P70 {
    public final Context a;
    public final AudioManager c;
    public TextToSpeech e;
    public volatile boolean f;
    public AudioFocusRequest h;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final C3639dU d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public final C8791wi g = new C8791wi();
    public final K70 i = new K70(this, 0);

    public P70(Context context) {
        this.a = context;
        this.c = (AudioManager) context.getSystemService("audio");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public static final Object b(P70 p70, C5592kl2 c5592kl2, boolean z, long j, InterfaceC4174fU interfaceC4174fU) {
        M70 m70;
        Object objP;
        C5592kl2 c5592kl3 = c5592kl2;
        int i = 1;
        p70.getClass();
        if (interfaceC4174fU instanceof M70) {
            m70 = (M70) interfaceC4174fU;
            int i2 = m70.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m70.U = i2 - Integer.MIN_VALUE;
            } else {
                m70 = new M70(p70, interfaceC4174fU);
            }
        } else {
            m70 = new M70(p70, interfaceC4174fU);
        }
        M70 m71 = m70;
        Object obj = m71.S;
        XU xu = XU.O;
        int i3 = m71.U;
        if (i3 == 0) {
            Gg3.i(obj);
            if (!z) {
                return Boolean.FALSE;
            }
            AudioManager audioManager = p70.c;
            if (audioManager.getMode() == 2 || audioManager.getMode() == 3) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("EVENT voice=hunter-ondevice skipped: audio mode=" + audioManager.getMode());
                return Boolean.FALSE;
            }
            C0673Gl2 c0673Gl2 = C0673Gl2.a;
            m71.R = c5592kl3;
            m71.U = 1;
            if (AbstractC8011tn2.o(c5592kl3.a)) {
                objP = Boolean.FALSE;
            } else {
                Context applicationContext = p70.a.getApplicationContext();
                C0465El2 c0465El2 = new C0465El2(new C5597kn(C0673Gl2.i(), false), 1);
                objP = C7191qj1.e0.P(c5592kl2, j, new C0153Bl2(applicationContext, c0465El2, null, i), c0465El2, new C0569Fl2(1, c0465El2, null), new N20(3, 2, null), C5324jl2.W, C0653Gg2.k0, m71);
            }
            obj = objP;
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C5592kl2 c5592kl4 = m71.R;
            Gg3.i(obj);
            c5592kl3 = c5592kl4;
        }
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c(zBooleanValue ? AbstractC6494o8.j("EVENT voice=hunter-ondevice (asleep floor) chars=", c5592kl3.a.length()) : "EVENT voice=hunter-ondevice could not say it - the phone's voice takes it");
        return bool;
    }

    public final void a() {
        try {
            AudioFocusRequest audioFocusRequest = this.h;
            if (!(audioFocusRequest instanceof AudioFocusRequest)) {
                audioFocusRequest = null;
            }
            if (audioFocusRequest != null) {
                this.c.abandonAudioFocusRequest(audioFocusRequest);
            }
        } catch (Exception unused) {
        }
        this.h = null;
    }

    public final void c(TextToSpeech textToSpeech, String str) {
        try {
            AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(3).setAudioAttributes(new AudioAttributes.Builder().setUsage(16).setContentType(1).build()).build();
            this.h = audioFocusRequestBuild;
            this.c.requestAudioFocus(audioFocusRequestBuild);
        } catch (Exception unused) {
        }
        String strD = AbstractC6079mb1.d(System.currentTimeMillis(), "maya_event_");
        textToSpeech.setOnUtteranceProgressListener(new N70(this, 0));
        textToSpeech.speak(str, 1, new Bundle(), strD);
    }

    public final void d() {
        this.b.removeCallbacks(this.i);
        a();
        try {
            TextToSpeech textToSpeech = this.e;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
            TextToSpeech textToSpeech2 = this.e;
            if (textToSpeech2 != null) {
                textToSpeech2.shutdown();
            }
        } catch (Exception unused) {
        }
        this.e = null;
        this.f = false;
        this.g.clear();
    }

    public final boolean e(String str) {
        List<String> listSingletonList = Collections.singletonList(str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listSingletonList, 10));
        for (String str2 : listSingletonList) {
            C0881Il2 c0881Il2 = C5592kl2.c;
            arrayList.add(B53.d(str2));
        }
        return f(arrayList, 4000L);
    }

    public final boolean f(List list, long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC8011tn2.o(((C5592kl2) obj).a)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        C8289uq0 c8289uq0 = V70.b;
        Context context = this.a;
        boolean z = c8289uq0.r(context).a.getBoolean("_speak_when_silent", false);
        AudioManager audioManager = this.c;
        if (!z && audioManager.getRingerMode() == 0) {
            AbstractC3806e6.c("EVENT quiet: ringer silent (Settings me 'silent pe bhi bolo' hai)");
            return false;
        }
        if (!z) {
            try {
                Object systemService = context.getSystemService("notification");
                NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                if (notificationManager != null && notificationManager.getCurrentInterruptionFilter() != 1 && notificationManager.getCurrentInterruptionFilter() != 0) {
                    AbstractC3806e6.c("EVENT quiet: do not disturb on");
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        if (audioManager.getMode() == 2 || audioManager.getMode() == 3) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.u("EVENT quiet: audio mode=", audioManager.getMode(), " (call, or a mode a session left behind)");
            return false;
        }
        this.b.removeCallbacks(this.i);
        AbstractC5030if3.f(this.d, null, 0, new O70(arrayList, this, j, null), 3);
        return true;
    }
}
