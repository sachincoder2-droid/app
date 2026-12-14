package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.SystemClock;
import com.getmaya.android.R;

/* JADX INFO: renamed from: kv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5630kv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ CG2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5630kv0(Context context, Object obj, CG2 cg2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = obj;
        this.U = cg2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5630kv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5630kv0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        AudioTrack audioTrackBuild;
        Gg3.i(obj);
        C5080ir1 c5080ir1 = new C5080ir1(this.S, this.T);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C5498kQ1 c5498kQ1 = new C5498kQ1();
        c5498kQ1.O = -1L;
        C5498kQ1 c5498kQ2 = new C5498kQ1();
        AudioTrack audioTrack = null;
        try {
            audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(24000).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(AudioTrack.getMinBufferSize(24000, 4, 2), 24000)).setTransferMode(1).build();
            try {
                audioTrackBuild.play();
                c5080ir1.b("[happy] हाँ जान। [love] मैं सुन रही हूँ।", C7091qM2.g0, new C5881lr(3, jElapsedRealtime, c5498kQ1, c5498kQ2, audioTrackBuild));
            } catch (Exception unused) {
                audioTrack = audioTrackBuild;
                audioTrackBuild = audioTrack;
            }
        } catch (Exception unused2) {
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        long j = c5498kQ2.O;
        long j2 = (1000 * j) / 48000;
        if (audioTrackBuild != null) {
            try {
                long j3 = j / ((long) 2);
                long jElapsedRealtime3 = SystemClock.elapsedRealtime() + Math.min(500 + j2, 15000L);
                while (audioTrackBuild.getPlaybackHeadPosition() < j3 && SystemClock.elapsedRealtime() < jElapsedRealtime3) {
                    Thread.sleep(40L);
                }
                audioTrackBuild.stop();
            } catch (Throwable unused3) {
            }
            try {
                audioTrackBuild.release();
            } catch (Throwable unused4) {
            }
        }
        long j4 = c5498kQ1.O;
        CG2 cg2 = this.U;
        return j4 >= 0 ? new C5911ly1(Boolean.TRUE, cg2.a(new Object[]{Ve3.f(j4), Ve3.f(j2), Ve3.f(jElapsedRealtime2)}, R.string.settings_voice_hunter_probe_ok)) : new C5911ly1(Boolean.FALSE, cg2.a(new Object[0], R.string.settings_voice_hunter_probe_none));
    }
}
