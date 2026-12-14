package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Jw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1028Jw1 {
    public static final ArrayList a = new ArrayList();

    public static String a(Context context) {
        Object nu1;
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            Map mapB = b();
            List<AudioRecordingConfiguration> activeRecordingConfigurations = audioManager.getActiveRecordingConfigurations();
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(activeRecordingConfigurations, 10));
            for (AudioRecordingConfiguration audioRecordingConfiguration : activeRecordingConfigurations) {
                arrayList.add(new C7443rg1(audioRecordingConfiguration.getClientAudioSource(), audioRecordingConfiguration.getClientAudioSessionId(), (String) mapB.get(Integer.valueOf(audioRecordingConfiguration.getClientAudioSessionId())), Build.VERSION.SDK_INT >= 29 ? Boolean.valueOf(audioRecordingConfiguration.isClientSilenced()) : null));
            }
            nu1 = B53.b(arrayList, audioManager.getMode());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            nu1 = AbstractC6079mb1.e("holders at the first busy: unreadable (", thA.getClass().getSimpleName(), ")");
        }
        return (String) nu1;
    }

    public static Map b() {
        Object nu1;
        HashMap map;
        Object nu2;
        try {
            ArrayList arrayList = a;
            synchronized (arrayList) {
                map = new HashMap();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C0924Iw1 c0924Iw1 = (C0924Iw1) it.next();
                    AudioRecord audioRecord = (AudioRecord) c0924Iw1.a.get();
                    if (audioRecord != null) {
                        try {
                            boolean z = true;
                            if (audioRecord.getState() != 1 || audioRecord.getRecordingState() != 3) {
                                z = false;
                            }
                            nu2 = Boolean.valueOf(z);
                        } catch (Throwable th) {
                            nu2 = new NU1(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (nu2 instanceof NU1) {
                            nu2 = obj;
                        }
                        if (((Boolean) nu2).booleanValue()) {
                            map.put(Integer.valueOf(audioRecord.getAudioSessionId()), c0924Iw1.b);
                        }
                    }
                    if (audioRecord == null) {
                        it.remove();
                    }
                }
            }
            nu1 = map;
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        R50 r50 = R50.O;
        boolean z2 = nu1 instanceof NU1;
        Object obj2 = nu1;
        if (z2) {
            obj2 = r50;
        }
        return (Map) obj2;
    }

    public static void c(AudioRecord audioRecord, String str) {
        try {
            ArrayList arrayList = a;
            synchronized (arrayList) {
                AbstractC8159uM.w(arrayList, new C8006tm1(audioRecord, 4), true);
                arrayList.add(new C0924Iw1(new WeakReference(audioRecord), str));
                while (true) {
                    ArrayList arrayList2 = a;
                    if (arrayList2.size() > 16) {
                        arrayList2.remove(0);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
