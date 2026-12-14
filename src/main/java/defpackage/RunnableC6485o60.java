package defpackage;

import android.app.job.JobParameters;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.media.audiofx.AudioEffect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import android.view.Surface;
import android.view.ViewParent;
import android.view.WindowManager;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.getmaya.android.core.MayaForegroundService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: o60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6485o60 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ RunnableC6485o60(int i, Object obj, Object obj2) {
        this.O = i;
        this.Q = obj;
        this.P = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4075f60 interfaceC4075f60;
        Executor executor;
        int i;
        Boolean boolH;
        int i2 = 2;
        int i3 = 25;
        int i4 = 5;
        int i5 = 27;
        int i6 = 4;
        int i7 = 3;
        int i8 = 0;
        switch (this.O) {
            case 0:
                ((InterfaceC0064Ap1) ((Map.Entry) this.Q).getKey()).b((EnumC1118Kt) this.P);
                return;
            case 1:
                ((InterfaceC0064Ap1) this.Q).b((EnumC1118Kt) this.P);
                return;
            case 2:
                LinkedHashMap linkedHashMap = ((C7288r60) this.Q).O;
                InterfaceC0064Ap1 interfaceC0064Ap1 = (InterfaceC0064Ap1) this.P;
                interfaceC0064Ap1.getClass();
                linkedHashMap.remove(interfaceC0064Ap1);
                return;
            case 3:
                C8360v60 c8360v60 = ((C7824t60) this.Q).j;
                switch (AbstractC0094Ax.C(c8360v60.C)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        MediaCodec.CodecException codecException = (MediaCodec.CodecException) this.P;
                        c8360v60.b(1, codecException.getMessage(), codecException);
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(NK.r(c8360v60.C)));
                }
            case 4:
                C7824t60 c7824t60 = (C7824t60) this.Q;
                MediaFormat mediaFormat = (MediaFormat) this.P;
                if (c7824t60.i) {
                    String str = c7824t60.j.a;
                    return;
                }
                switch (AbstractC0094Ax.C(c7824t60.j.C)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        synchronized (c7824t60.j.b) {
                            C8360v60 c8360v61 = c7824t60.j;
                            interfaceC4075f60 = c8360v61.q;
                            executor = c8360v61.r;
                            break;
                        }
                        try {
                            executor.execute(new RunnableC6485o60(i4, interfaceC4075f60, mediaFormat));
                            return;
                        } catch (RejectedExecutionException unused) {
                            String str2 = c7824t60.j.a;
                            return;
                        }
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(NK.r(c7824t60.j.C)));
                }
            case 5:
                ((InterfaceC4075f60) this.Q).c(new O2((MediaFormat) this.P, 11));
                return;
            case 6:
                ((InterfaceC4075f60) this.Q).a((Y50) this.P);
                return;
            case 7:
                ((InterfaceC3272c60) this.Q).a((Surface) this.P);
                return;
            case 8:
                break;
            case 9:
                final P70 p70 = (P70) this.Q;
                String str3 = ((C5592kl2) this.P).a;
                TextToSpeech textToSpeech = p70.e;
                if (textToSpeech != null && p70.f) {
                    p70.c(textToSpeech, str3);
                    return;
                }
                p70.g.h(str3);
                if (textToSpeech == null) {
                    p70.e = new TextToSpeech(p70.a.getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: L70
                        @Override // android.speech.tts.TextToSpeech.OnInitListener
                        public final void onInit(int i9) {
                            Object next;
                            Set<Voice> voices;
                            int iIsLanguageAvailable;
                            P70 p71 = p70;
                            if (i9 != 0) {
                                File file = AbstractC3806e6.a;
                                AbstractC0094Ax.u("EVENT device voice init failed (", i9, ")");
                                p71.g.clear();
                                return;
                            }
                            TextToSpeech textToSpeech2 = p71.e;
                            if (textToSpeech2 == null) {
                                return;
                            }
                            textToSpeech2.setAudioAttributes(new AudioAttributes.Builder().setUsage(16).setContentType(1).build());
                            Iterator it = AbstractC6820pM.i(new Locale("en", "IN"), Locale.UK, Locale.US).iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                iIsLanguageAvailable = textToSpeech2.isLanguageAvailable((Locale) next);
                                if (iIsLanguageAvailable == 0 || iIsLanguageAvailable == 1) {
                                    break;
                                }
                            } while (iIsLanguageAvailable != 2);
                            Locale locale = (Locale) next;
                            if (locale != null) {
                                textToSpeech2.setLanguage(locale);
                            }
                            try {
                                voices = textToSpeech2.getVoices();
                            } catch (Exception unused2) {
                                voices = null;
                            }
                            if (voices != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : voices) {
                                    Voice voice = (Voice) obj;
                                    Locale locale2 = voice.getLocale();
                                    if (AbstractC2894ag3.b(locale2 != null ? locale2.getLanguage() : null, "en") && !voice.isNetworkConnectionRequired()) {
                                        Set<String> features = voice.getFeatures();
                                        if (features == null) {
                                            features = V50.O;
                                        }
                                        if (!features.contains("notInstalled")) {
                                            arrayList.add(obj);
                                        }
                                    }
                                }
                                Voice voice2 = (Voice) AbstractC6552oM.X(arrayList, B52.b(C5120j10.o0, C5120j10.p0, C5120j10.q0));
                                if (voice2 != null) {
                                    try {
                                        textToSpeech2.setVoice(voice2);
                                    } catch (Exception unused3) {
                                    }
                                }
                            }
                            p71.f = true;
                            p71.b.post(new RunnableC6485o60(8, p71, textToSpeech2));
                        }
                    });
                    return;
                }
                return;
            case 10:
                C2272Vv2 c2272Vv2 = (C2272Vv2) this.P;
                C8097u70 c8097u70 = FirebaseMessaging.k;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.Q;
                firebaseMessaging.getClass();
                try {
                    c2272Vv2.b(firebaseMessaging.a());
                    return;
                } catch (Exception e) {
                    c2272Vv2.a(e);
                    return;
                }
            case 11:
                ((C1494Oj0) this.Q).a((Context) this.P);
                return;
            case 12:
                C1414Np0 c1414Np0 = (C1414Np0) this.Q;
                AudioRecord audioRecordG = (AudioRecord) this.P;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        if (C1414Np0.e(arrayList, audioRecordG)) {
                            byte[] bArr = new byte[1280];
                            Boolean bool = null;
                            int i9 = 0;
                            int i10 = 0;
                            long j = 0;
                            long j2 = 0;
                            while (c1414Np0.f) {
                                int i11 = audioRecordG.read(bArr, i8, 1280);
                                if (i11 <= 0) {
                                    i8 = i10 + 1;
                                }
                                if (i11 > 0) {
                                    i = 1;
                                } else if (i11 == -6 || i8 >= 25) {
                                    i = i9 < 1 ? i7 : 4;
                                } else {
                                    i = i2;
                                }
                                int iC = AbstractC0094Ax.C(i);
                                if (iC != 0) {
                                    if (iC == 1) {
                                        Thread.sleep(20L);
                                        i10 = i8;
                                    } else if (iC == i2) {
                                        i9++;
                                        AbstractC3806e6.c("RING mic reopen");
                                        C1414Np0.f(audioRecordG);
                                        audioRecordG = C1414Np0.g();
                                        if (audioRecordG != null) {
                                            if (!C1414Np0.e(arrayList, audioRecordG)) {
                                            }
                                            i8 = 0;
                                            i10 = 0;
                                        }
                                        c1414Np0.c("mic_reopen");
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            ((AudioEffect) it.next()).release();
                                        }
                                    } else if (iC == i7) {
                                        c1414Np0.c("mic_dead");
                                        Iterator it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            ((AudioEffect) it2.next()).release();
                                        }
                                    }
                                    i8 = 0;
                                } else {
                                    byte[] bArrCopyOf = c1414Np0.g ? new byte[i11] : Arrays.copyOf(bArr, i11);
                                    if (c1414Np0.f) {
                                        try {
                                            c1414Np0.a.k(bArrCopyOf);
                                            break;
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (!c1414Np0.g && i11 > 0) {
                                        int iMin = Math.min(i11, 1280);
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 >= iMin) {
                                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                if (j == 0) {
                                                    j = jElapsedRealtime;
                                                }
                                                long j3 = jElapsedRealtime - j;
                                                if (j3 >= 2000) {
                                                    if (jElapsedRealtime - j2 >= 1000) {
                                                        boolH = c1414Np0.h(audioRecordG);
                                                        j2 = jElapsedRealtime;
                                                    } else {
                                                        boolH = bool;
                                                    }
                                                    int i13 = Build.VERSION.SDK_INT;
                                                    if (j3 >= 2000 && i13 >= 29) {
                                                        Boolean bool2 = Boolean.TRUE;
                                                        if (!AbstractC2894ag3.b(boolH, bool2)) {
                                                            if (!AbstractC2894ag3.b(boolH, Boolean.FALSE) && j3 >= 8000) {
                                                            }
                                                        }
                                                        File file = AbstractC3806e6.a;
                                                        AbstractC3806e6.c("RING mic zeros " + j3 + "ms platformSilenced=" + (boolH == null ? "unknown" : boolH) + " sdk=" + i13);
                                                        c1414Np0.c(AbstractC2894ag3.b(boolH, bool2) ? "mic_silenced" : "mic_zeros");
                                                        Iterator it3 = arrayList.iterator();
                                                        while (it3.hasNext()) {
                                                            ((AudioEffect) it3.next()).release();
                                                        }
                                                    }
                                                    bool = boolH;
                                                    i2 = 2;
                                                }
                                                i7 = 3;
                                                i8 = 0;
                                                i10 = 0;
                                            } else if (bArr[i12] == 0) {
                                                i12++;
                                            }
                                        }
                                    }
                                    j = 0;
                                    j2 = 0;
                                    i2 = 2;
                                    i7 = 3;
                                    i8 = 0;
                                    i10 = 0;
                                    bool = null;
                                }
                            }
                            Iterator it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                ((AudioEffect) it4.next()).release();
                            }
                        } else {
                            c1414Np0.c("mic_start");
                            Iterator it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                ((AudioEffect) it5.next()).release();
                            }
                        }
                    } catch (InterruptedException unused3) {
                        Iterator it6 = arrayList.iterator();
                        while (it6.hasNext()) {
                            ((AudioEffect) it6.next()).release();
                        }
                    } catch (Exception e2) {
                        c1414Np0.c("mic_" + e2.getClass().getSimpleName());
                        Iterator it7 = arrayList.iterator();
                        while (it7.hasNext()) {
                            ((AudioEffect) it7.next()).release();
                        }
                    }
                    C1414Np0.f(audioRecordG);
                    return;
                } catch (Throwable th) {
                    Iterator it8 = arrayList.iterator();
                    while (it8.hasNext()) {
                        ((AudioEffect) it8.next()).release();
                    }
                    C1414Np0.f(audioRecordG);
                    throw th;
                }
            case TYPE_UINT32_VALUE:
                ((C7937tX1) this.Q).d();
                C7937tX1 c7937tX1 = (C7937tX1) this.P;
                if (c7937tX1 != null) {
                    c7937tX1.d();
                    return;
                }
                return;
            case TYPE_ENUM_VALUE:
                C2272Vv2 c2272Vv3 = (C2272Vv2) this.P;
                C1234Lw0 c1234Lw0 = (C1234Lw0) this.Q;
                c1234Lw0.getClass();
                try {
                    c2272Vv3.b(c1234Lw0.c());
                    return;
                } catch (Exception e3) {
                    c2272Vv3.a(e3);
                    return;
                }
            case TYPE_SFIXED32_VALUE:
                int i14 = JobInfoSchedulerService.O;
                ((JobInfoSchedulerService) this.Q).jobFinished((JobParameters) this.P, false);
                return;
            case 16:
                ((C1807Rj1) ((RA0) this.Q).P).g((LO0) this.P);
                return;
            case TYPE_SINT32_VALUE:
                MO0 mo0 = (MO0) ((C1807Rj1) ((RA0) this.Q).P).c();
                C3229bx c3229bx = (C3229bx) this.P;
                if (mo0 == null) {
                    c3229bx.c(new IllegalStateException("Observable has not yet been initialized with a value."));
                    return;
                } else {
                    c3229bx.b(mo0.a);
                    return;
                }
            case TYPE_SINT64_VALUE:
                LO0 lo0 = (LO0) this.Q;
                if (lo0.O.get()) {
                    MO0 mo1 = (MO0) this.P;
                    mo1.getClass();
                    lo0.P.b(mo1.a);
                    return;
                }
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                MayaForegroundService mayaForegroundService = (MayaForegroundService) this.Q;
                QJ qj = mayaForegroundService.b0;
                if (qj == null) {
                    qj = new QJ(mayaForegroundService.getApplicationContext());
                    qj.T = new C2986b21(mayaForegroundService, 19);
                    mayaForegroundService.b0 = qj;
                }
                Context context = (Context) qj.P;
                if (Settings.canDrawOverlays(context)) {
                    JK jk = (JK) qj.R;
                    if (jk == null) {
                        jk = new JK(context);
                        jk.setOnStop(new PJ(qj, 0));
                        jk.setOnMinimize(new PJ(qj, 1));
                        jk.setOnExpand(new PJ(qj, 2));
                        qj.R = jk;
                    }
                    jk.setTitle((String) this.P);
                    qj.O = false;
                    jk.setCollapsed(false);
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) qj.S;
                    if (layoutParams == null) {
                        layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 776, -3);
                        layoutParams.gravity = 8388659;
                        int i15 = Build.VERSION.SDK_INT;
                        if (i15 >= 30) {
                            layoutParams.setFitInsetsTypes(0);
                            layoutParams.layoutInDisplayCutoutMode = 3;
                        } else if (i15 >= 28) {
                            layoutParams.layoutInDisplayCutoutMode = 1;
                        }
                        qj.S = layoutParams;
                    }
                    qj.c(layoutParams, false);
                    try {
                        ViewParent parent = jk.getParent();
                        WindowManager windowManager = (WindowManager) qj.Q;
                        if (parent == null) {
                            windowManager.addView(jk, layoutParams);
                        } else {
                            windowManager.updateViewLayout(jk, layoutParams);
                        }
                        return;
                    } catch (Exception unused4) {
                        qj.R = null;
                        qj.S = null;
                        return;
                    }
                }
                return;
            case 20:
                MediaPlayer mediaPlayer = (MediaPlayer) this.P;
                try {
                    mediaPlayer.stop();
                    break;
                } catch (Throwable unused5) {
                }
                try {
                    mediaPlayer.release();
                    break;
                } catch (Throwable unused6) {
                }
                C2195Vc1 c2195Vc1 = (C2195Vc1) this.Q;
                AbstractC5030if3.f(c2195Vc1.x, null, 0, new C1883Sc1(c2195Vc1, null), 3);
                return;
            case 21:
                C2415Xf1 c2415Xf1 = (C2415Xf1) this.Q;
                c2415Xf1.getClass();
                ((InterfaceC1550Ox0) this.P).d(c2415Xf1);
                return;
            case 22:
                ((GK1) this.Q).a((C1105Kp2) this.P);
                return;
            case 23:
                ((WK1) ((C1563Pa1) this.Q).P).b0.a((C1105Kp2) this.P);
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7889tL1 c7889tL1 = (C7889tL1) this.Q;
                c7889tL1.getClass();
                C5325jm c5325jm = (C5325jm) this.P;
                C8157uL1 c8157uL1 = c5325jm.a;
                try {
                    if (c8157uL1.a == null) {
                        AbstractC3162bg3.g().execute(new RunnableC6485o60(i3, c8157uL1, c7889tL1.b(c5325jm)));
                    } else {
                        AbstractC3162bg3.g().execute(new RunnableC6485o60(26, c8157uL1, c7889tL1.c(c5325jm)));
                    }
                    return;
                } catch (C0195Bw0 e4) {
                    AbstractC3162bg3.g().execute(new RunnableC6485o60(i5, c8157uL1, e4));
                    return;
                } catch (OutOfMemoryError e5) {
                    AbstractC3162bg3.g().execute(new RunnableC6485o60(i5, c8157uL1, new C0195Bw0(0, "Processing failed due to low memory.", e5)));
                    return;
                } catch (RuntimeException e6) {
                    AbstractC3162bg3.g().execute(new RunnableC6485o60(i5, c8157uL1, new C0195Bw0(0, "Processing failed.", e6)));
                    return;
                }
            case 25:
                TT1 tt1 = ((C8157uL1) this.Q).f;
                tt1.getClass();
                AbstractC3672db3.d();
                if (tt1.g) {
                    return;
                }
                Re3.f("onImageCaptured() must be called before onFinalResult()", tt1.c.P.isDone());
                tt1.a();
                C0466Em c0466Em = tt1.a;
                c0466Em.getClass();
                c0466Em.b.execute(new PO1(i4, c0466Em, (InterfaceC1446Nx0) this.P));
                return;
            case 26:
                TT1 tt2 = ((C8157uL1) this.Q).f;
                tt2.getClass();
                AbstractC3672db3.d();
                if (tt2.g) {
                    return;
                }
                Re3.f("onImageCaptured() must be called before onFinalResult()", tt2.c.P.isDone());
                tt2.a();
                C0466Em c0466Em2 = tt2.a;
                c0466Em2.getClass();
                c0466Em2.b.execute(new PO1(6, c0466Em2, (C6666om0) this.P));
                return;
            case 27:
                TT1 tt3 = ((C8157uL1) this.Q).f;
                tt3.getClass();
                AbstractC3672db3.d();
                if (tt3.g) {
                    return;
                }
                Re3.f("onImageCaptured() must be called before onFinalResult()", tt3.c.P.isDone());
                tt3.a();
                AbstractC3672db3.d();
                C0466Em c0466Em3 = tt3.a;
                c0466Em3.getClass();
                c0466Em3.b.execute(new PO1(i6, c0466Em3, (C0195Bw0) this.P));
                return;
            case 28:
                ((ProfileInstallerInitializer) this.Q).getClass();
                (Build.VERSION.SDK_INT >= 28 ? OL1.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC3256c3((Context) this.P, i6), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            default:
                ((VO1) this.Q).c.execute(new RunnableC1963Sw1((InterfaceC3807e60) this.P, i7));
                return;
        }
        while (true) {
            P70 p71 = (P70) this.Q;
            C8791wi c8791wi = p71.g;
            if (!(!c8791wi.isEmpty())) {
                return;
            } else {
                p71.c((TextToSpeech) this.P, (String) c8791wi.o());
            }
        }
    }

    public /* synthetic */ RunnableC6485o60(Context context) {
        this.O = 11;
        this.Q = C1494Oj0.a;
        this.P = context;
    }
}
