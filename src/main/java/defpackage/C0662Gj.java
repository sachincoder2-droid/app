package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Gj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0662Gj implements InterfaceC0454Ej {
    public final AudioRecord a;
    public final C7197ql b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicReference e = new AtomicReference(null);
    public final int f;
    public final int g;
    public C6666om0 h;
    public Executor i;
    public long j;
    public C0558Fj k;

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    public C0662Gj(C7197ql c7197ql, Context context) throws C0350Dj {
        boolean z;
        int i = c7197ql.b;
        int i2 = c7197ql.c;
        int i3 = c7197ql.d;
        if (i <= 0 || i2 <= 0) {
            z = false;
        } else {
            if (AudioRecord.getMinBufferSize(i, i2 == 1 ? 16 : 12, i3) > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        int i4 = c7197ql.b;
        if (!z) {
            throw new UnsupportedOperationException(String.format("The combination of sample rate %d, channel count %d and audio format %d is not supported.", Integer.valueOf(i4), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        this.b = c7197ql;
        this.g = c7197ql.a();
        int minBufferSize = AudioRecord.getMinBufferSize(i4, i2 == 1 ? 16 : 12, i3);
        Re3.f(null, minBufferSize > 0);
        int i5 = minBufferSize * 2;
        this.f = i5;
        int i6 = Build.VERSION.SDK_INT;
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i4).setChannelMask(i2 == 1 ? 16 : 12).setEncoding(i3).build();
        AudioRecord.Builder builderB = AbstractC2880ae.b();
        if (i6 >= 31 && context != null) {
            AbstractC5022ie.c(builderB, context);
        }
        AbstractC2880ae.d(builderB, c7197ql.a);
        AbstractC2880ae.c(builderB, audioFormatBuild);
        AbstractC2880ae.e(builderB, i5);
        AudioRecord audioRecordA = AbstractC2880ae.a(builderB);
        this.a = audioRecordA;
        if (audioRecordA.getState() == 1) {
            return;
        }
        audioRecordA.release();
        throw new C0350Dj("Unable to initialize AudioRecord");
    }

    public final void a() {
        Re3.f("AudioStream has been released.", !this.c.get());
    }

    public final void b(boolean z) {
        Executor executor = this.i;
        C6666om0 c6666om0 = this.h;
        if (executor == null || c6666om0 == null || Objects.equals(this.e.getAndSet(Boolean.valueOf(z)), Boolean.valueOf(z))) {
            return;
        }
        executor.execute(new RunnableC9600zj(c6666om0, z, 1));
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void d() throws C0350Dj {
        a();
        AtomicBoolean atomicBoolean = this.d;
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        AudioRecord audioRecord = this.a;
        audioRecord.startRecording();
        boolean z = false;
        if (audioRecord.getRecordingState() != 3) {
            atomicBoolean.set(false);
            throw new C0350Dj("Unable to start AudioRecord with state: " + audioRecord.getRecordingState());
        }
        this.j = 0L;
        this.e.set(null);
        if (Build.VERSION.SDK_INT >= 29) {
            AudioRecordingConfiguration audioRecordingConfigurationA = AbstractC4486ge.a(audioRecord);
            z = audioRecordingConfigurationA != null && AbstractC4486ge.b(audioRecordingConfigurationA);
        }
        b(z);
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void e() {
        C0558Fj c0558Fj;
        if (this.c.getAndSet(true)) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        AudioRecord audioRecord = this.a;
        if (i >= 29 && (c0558Fj = this.k) != null) {
            AbstractC4486ge.d(audioRecord, c0558Fj);
        }
        audioRecord.release();
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void f() {
        a();
        if (this.d.getAndSet(false)) {
            AudioRecord audioRecord = this.a;
            audioRecord.stop();
            if (audioRecord.getRecordingState() != 1) {
                audioRecord.getRecordingState();
            }
        }
    }

    @Override // defpackage.InterfaceC0454Ej
    public final void g(C6666om0 c6666om0, ExecutorC3804e52 executorC3804e52) {
        Re3.f("AudioStream can not be started when setCallback.", !this.d.get());
        a();
        this.h = c6666om0;
        this.i = executorC3804e52;
        if (Build.VERSION.SDK_INT >= 29) {
            C0558Fj c0558Fj = this.k;
            AudioRecord audioRecord = this.a;
            if (c0558Fj != null) {
                AbstractC4486ge.d(audioRecord, c0558Fj);
            }
            if (this.k == null) {
                this.k = new C0558Fj(this);
            }
            AbstractC4486ge.c(audioRecord, executorC3804e52, this.k);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    @Override // defpackage.InterfaceC0454Ej
    public final C8000tl read(ByteBuffer byteBuffer) {
        a();
        Re3.f("AudioStream has not been started.", this.d.get());
        AudioRecord audioRecord = this.a;
        int i = audioRecord.read(byteBuffer, this.f);
        long jNanoTime = 0;
        if (i > 0) {
            byteBuffer.limit(i);
            if (BZ.a.d(C1078Kj.class) != null) {
                jNanoTime = -1;
            } else {
                AudioTimestamp audioTimestamp = new AudioTimestamp();
                if (AbstractC3148be.b(audioRecord, audioTimestamp, 0) == 0) {
                    long jD = audioTimestamp.nanoTime + AbstractC2874ac3.d(this.b.b, this.j - audioTimestamp.framePosition);
                    if (jD >= 0) {
                        jNanoTime = jD;
                    }
                } else {
                    jNanoTime = -1;
                }
            }
            if (jNanoTime == -1) {
                jNanoTime = System.nanoTime();
            }
            this.j = AbstractC2874ac3.f(this.g, i) + this.j;
        }
        return new C8000tl(i, jNanoTime);
    }
}
