package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: oU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6585oU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MainActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6585oU0(MainActivity mainActivity, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mainActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6585oU0 c6585oU0 = (C6585oU0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6585oU0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6585oU0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        AtomicBoolean atomicBoolean = AbstractC6377nh1.a;
        Context applicationContext = this.S.getApplicationContext();
        AtomicBoolean atomicBoolean2 = AbstractC6377nh1.a;
        if (!atomicBoolean2.get()) {
            Context applicationContext2 = applicationContext.getApplicationContext();
            int[] iArr = C4103fC0.a;
            long jA = C4103fC0.a(applicationContext2);
            String strD = C4103fC0.d(applicationContext2);
            if (jA != 0 && strD != null && strD.length() != 0 && jA != -2446057821426233134L && !Boolean.valueOf(strD.equalsIgnoreCase((String) C4103fC0.b.getValue())).booleanValue() && atomicBoolean2.compareAndSet(false, true)) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = applicationContext2.getResources().openRawResourceFd(R.raw.modmc);
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build());
                    try {
                        mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                        AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, null);
                        mediaPlayer.setOnCompletionListener(new C5841lh1());
                        mediaPlayer.setOnErrorListener(new C6109mh1());
                        mediaPlayer.prepare();
                        mediaPlayer.start();
                        AbstractC3806e6.c("MODTRAP played");
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("MODTRAP failed ".concat(e.getClass().getSimpleName()));
                }
            }
        }
        return UG2.a;
    }
}
