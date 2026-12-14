package defpackage;

import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Fj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0558Fj extends AudioManager.AudioRecordingCallback {
    public final /* synthetic */ C0662Gj a;

    public C0558Fj(C0662Gj c0662Gj) {
        this.a = c0662Gj;
    }

    @Override // android.media.AudioManager.AudioRecordingCallback
    public final void onRecordingConfigChanged(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) it.next();
            int iA = AbstractC3148be.a(audioRecordingConfiguration);
            C0662Gj c0662Gj = this.a;
            if (iA == c0662Gj.a.getAudioSessionId()) {
                c0662Gj.b(AbstractC4486ge.b(audioRecordingConfiguration));
                return;
            }
        }
    }
}
