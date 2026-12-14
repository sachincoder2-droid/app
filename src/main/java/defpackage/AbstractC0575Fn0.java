package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Fn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0575Fn0 {
    public static final List a;
    public static final List b;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List listI = AbstractC6820pM.i(new C0159Bn0("Hey Maya, aaj ka din bahut accha guzra, maza aaya", "Phone in your hand, your normal voice."), new C0159Bn0("Mummy se baat hui, main thodi der me aa raha hoon", "Normal voice, in Hindi, like you talk every day."), new C0159Bn0("The morning train reaches the station at seven thirty", "In English this time."), new C0159Bn0("Ek, do, teen, chaar, paanch, chhe, saat, aath", "Put the phone on the table, about an arm's length away."), new C0159Bn0("Shaadi me gaana bahut zor se baj raha tha", "A little louder, as if the room is noisy."), new C0159Bn0("Sun na, aaj ka kaam bahut jaldi khatam hua", "Quietly, almost like a whisper-talk."));
        a = listI;
        b = AbstractC6820pM.i(listI.get(3), listI.get(1), listI.get(4));
    }

    public static float[] a(Context context, int i) {
        O63.b = AbstractC9316yf3.f(AbstractC9316yf3.c(((long) i) * 1000, 0L) + 2000, 15000L) + SystemClock.elapsedRealtime();
        File file = AbstractC3806e6.a;
        AbstractC0094Ax.u("GUARD enrol hold: live mic and wake word off for a ", i, "s take");
        try {
            return f(context, i);
        } finally {
            O63.b = SystemClock.elapsedRealtime() + 1500;
        }
    }

    public static AbstractC0055An0 b(Context context, String str, String str2, List list, List list2, boolean z) {
        C5911ly1 c5911ly1;
        C0561Fj2 c0561Fj2G = C0561Fj2.g.g(context);
        if (c0561Fj2G == null) {
            return new C8813wn0("Speaker model nahi mila.");
        }
        if (list.isEmpty()) {
            return new C8813wn0("Koi acchi recording nahi mili.");
        }
        if (!z) {
            C9238yN2 c9238yN2 = C9238yN2.a;
            String str3 = c0561Fj2G.d;
            C9238yN2.s();
            synchronized (C9238yN2.j) {
                try {
                    c5911ly1 = null;
                    if (C9238yN2.D(str) < 0) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (!(((float[]) obj).length == 0)) {
                                arrayList.add(obj);
                            }
                        }
                        C9238yN2 c9238yN3 = C9238yN2.a;
                        C7638sP2 c7638sP2B = Gf3.b(arrayList, str3, str, C9238yN2.s0());
                        if (c7638sP2B != null) {
                            C7370rP2 c7370rP2 = c7638sP2B.a;
                            c5911ly1 = new C5911ly1(c7370rP2.b, c7370rP2.c);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (c5911ly1 != null) {
                String str4 = (String) c5911ly1.O;
                String str5 = (String) c5911ly1.P;
                C9238yN2 c9238yN4 = C9238yN2.a;
                if (!AbstractC2894ag3.b(str5, C9238yN2.U(str2))) {
                    return new C9617zn0(str4, str5);
                }
                AbstractC0055An0 abstractC0055An0D = d(context, str4, list, list2);
                return abstractC0055An0D instanceof C9349yn0 ? new C9081xn0(((C9349yn0) abstractC0055An0D).a, str5) : abstractC0055An0D;
            }
        }
        C9238yN2 c9238yN5 = C9238yN2.a;
        C9238yN2.i(str);
        C5911ly1 c5911ly1R = C9238yN2.r(str, str2, list, c0561Fj2G.d, 0.4f, "");
        String str6 = (String) c5911ly1R.O;
        String str7 = (String) c5911ly1R.P;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            float[] fArr = (float[]) it.next();
            C9238yN2 c9238yN6 = C9238yN2.a;
            C9238yN2.g0(str6, fArr);
        }
        C9238yN2 c9238yN7 = C9238yN2.a;
        if (!C9238yN2.F()) {
            C9238yN2.k0(true);
        }
        return new C9349yn0(str6, str7);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    public static AbstractC0055An0 c(Context context, String str, String str2, List list, List list2) {
        C5911ly1 c5911ly1;
        C0561Fj2 c0561Fj2G = C0561Fj2.g.g(context);
        if (c0561Fj2G == null) {
            return new C8813wn0("Speaker model nahi mila.");
        }
        if (list.isEmpty()) {
            return new C8813wn0("Koi acchi recording nahi mili.");
        }
        C9238yN2 c9238yN2 = C9238yN2.a;
        String strQ = C9238yN2.Q(str);
        C0561Fj2 c0561Fj2E = strQ != null ? C0457Ej2.e(context, strQ) : null;
        String str3 = c0561Fj2G.d;
        if (c0561Fj2E != null) {
            String str4 = c0561Fj2E.d;
            if (AbstractC2894ag3.b(str4, str3) || !(!list2.isEmpty())) {
                c5911ly1 = new C5911ly1(list, str3);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    float[] fArrE = c0561Fj2E.e((float[]) it.next());
                    if (fArrE != null) {
                        arrayList.add(fArrE);
                    }
                }
                c5911ly1 = new C5911ly1(arrayList, str4);
            }
        } else {
            c5911ly1 = new C5911ly1(list, str3);
        }
        C5911ly1 c5911ly1B = C9238yN2.a.b(str, str2, (List) c5911ly1.O, (String) c5911ly1.P, false);
        EnumC7362rN2 enumC7362rN2 = (EnumC7362rN2) c5911ly1B.O;
        String str5 = (String) c5911ly1B.P;
        int iOrdinal = enumC7362rN2.ordinal();
        if (iOrdinal == 4) {
            return new C8813wn0(AbstractC6079mb1.e("These takes don't sound like the voice saved as '", str5, "'. Nothing was changed — if it's you, record your voice again from the start instead."));
        }
        if (iOrdinal == 5) {
            return new C8813wn0("Koi acchi recording nahi mili.");
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            float[] fArr = (float[]) it2.next();
            C9238yN2 c9238yN3 = C9238yN2.a;
            C9238yN2.g0(str5, fArr);
        }
        C9238yN2 c9238yN4 = C9238yN2.a;
        C9238yN2.O();
        return new C9349yn0(str5, str2);
    }

    public static AbstractC0055An0 d(Context context, String str, List list, List list2) {
        Object next;
        String str2;
        C9238yN2 c9238yN2 = C9238yN2.a;
        Iterator it = C9238yN2.I().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.n((String) ((C7866tF2) next).O, str));
        C7866tF2 c7866tF2 = (C7866tF2) next;
        return (c7866tF2 == null || (str2 = (String) c7866tF2.P) == null) ? new C8813wn0(AbstractC6079mb1.e("'", str, "' ab saved nahi hai.")) : c(context, str, str2, list, list2);
    }

    public static float e(List list) {
        float f = 1.0f;
        if (list.size() < 2) {
            return 1.0f;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            int size2 = list.size();
            for (int i3 = i2; i3 < size2; i3++) {
                C0457Ej2 c0457Ej2 = C0561Fj2.g;
                float fD = C0457Ej2.d((float[]) list.get(i), (float[]) list.get(i3));
                if (fD < f) {
                    f = fD;
                }
            }
            i = i2;
        }
        return f;
    }

    public static float[] f(Context context, int i) {
        Iterable iterable;
        AutomaticGainControl automaticGainControlCreate;
        NoiseSuppressor noiseSuppressorCreate;
        AcousticEchoCanceler acousticEchoCancelerCreate;
        int iMin;
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        int i2 = 0;
        int mode = audioManager != null ? audioManager.getMode() : 0;
        if (audioManager != null) {
            try {
                audioManager.setMode(3);
            } catch (Throwable unused) {
            }
        }
        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
        if (minBufferSize <= 0) {
            if (audioManager != null) {
                try {
                    audioManager.setMode(mode);
                } catch (Throwable unused2) {
                }
            }
            return null;
        }
        try {
            AudioRecord audioRecord = new AudioRecord(7, 16000, 16, 2, Math.max(minBufferSize, 32000));
            if (audioRecord.getState() != 1) {
                audioRecord.release();
                if (audioManager != null) {
                    try {
                        audioManager.setMode(mode);
                    } catch (Throwable unused3) {
                    }
                }
                return null;
            }
            int audioSessionId = audioRecord.getAudioSessionId();
            if (audioSessionId == 0) {
                iterable = Q50.O;
            } else {
                ArrayList arrayList = new ArrayList();
                try {
                    if (AcousticEchoCanceler.isAvailable() && (acousticEchoCancelerCreate = AcousticEchoCanceler.create(audioSessionId)) != null) {
                        acousticEchoCancelerCreate.setEnabled(true);
                        arrayList.add(acousticEchoCancelerCreate);
                    }
                } catch (Throwable unused4) {
                }
                try {
                    if (NoiseSuppressor.isAvailable() && (noiseSuppressorCreate = NoiseSuppressor.create(audioSessionId)) != null) {
                        noiseSuppressorCreate.setEnabled(true);
                        arrayList.add(noiseSuppressorCreate);
                    }
                } catch (Throwable unused5) {
                }
                try {
                    if (AutomaticGainControl.isAvailable() && (automaticGainControlCreate = AutomaticGainControl.create(audioSessionId)) != null) {
                        automaticGainControlCreate.setEnabled(true);
                        arrayList.add(automaticGainControlCreate);
                    }
                } catch (Throwable unused6) {
                }
                iterable = arrayList;
            }
            int i3 = i * 16000;
            float[] fArr = new float[i3];
            short[] sArr = new short[3200];
            try {
                audioRecord.startRecording();
                AbstractC1028Jw1.c(audioRecord, "enrol");
                int i4 = 0;
                int i5 = 3200;
                while (i4 < i3) {
                    int i6 = audioRecord.read(sArr, i2, 3200);
                    if (i6 <= 0) {
                        break;
                    }
                    if (i5 > 0) {
                        iMin = Math.min(i5, i6);
                        i5 -= iMin;
                    } else {
                        iMin = i2;
                    }
                    while (iMin < i6 && i4 < i3) {
                        int i7 = i4 + 1;
                        fArr[i4] = sArr[iMin] / 32768.0f;
                        iMin++;
                        i4 = i7;
                    }
                    i2 = 0;
                }
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((AudioEffect) it.next()).release();
                }
                try {
                    audioRecord.stop();
                } catch (Throwable unused7) {
                }
                try {
                    audioRecord.release();
                } catch (Throwable unused8) {
                }
                if (audioManager != null) {
                    try {
                        audioManager.setMode(mode);
                    } catch (Throwable unused9) {
                    }
                }
                if (i4 < 16000) {
                    return null;
                }
                return i4 == i3 ? fArr : Arrays.copyOf(fArr, i4);
            } catch (Exception unused10) {
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((AudioEffect) it2.next()).release();
                }
                try {
                    audioRecord.stop();
                } catch (Throwable unused11) {
                }
                try {
                    audioRecord.release();
                } catch (Throwable unused12) {
                }
                if (audioManager != null) {
                    try {
                        audioManager.setMode(mode);
                    } catch (Throwable unused13) {
                    }
                }
                return null;
            } catch (Throwable th) {
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    ((AudioEffect) it3.next()).release();
                }
                try {
                    audioRecord.stop();
                } catch (Throwable unused14) {
                }
                try {
                    audioRecord.release();
                } catch (Throwable unused15) {
                }
                if (audioManager == null) {
                    throw th;
                }
                try {
                    audioManager.setMode(mode);
                    throw th;
                } catch (Throwable unused16) {
                    throw th;
                }
            }
        } catch (Exception unused17) {
            if (audioManager != null) {
                try {
                    audioManager.setMode(mode);
                } catch (Throwable unused18) {
                }
            }
            return null;
        }
    }
}
