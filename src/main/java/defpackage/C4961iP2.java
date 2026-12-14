package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.audiofx.EnvironmentalReverb;
import android.os.Handler;
import android.os.Looper;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: iP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4961iP2 {
    public final Context a;
    public AudioTrack b;
    public C1563Pa1 c;
    public Thread d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public volatile int f;

    public C4961iP2(Context context) {
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.media.MediaCodec] */
    public final void a(String str, C6547oK2 c6547oK2, int i) throws Throwable {
        Object next;
        AudioTrack audioTrack;
        int i2;
        byte[] bArr;
        ?? r0;
        ?? r1;
        int iDequeueInputBuffer;
        C6547oK2 c6547oK3 = c6547oK2;
        MediaExtractor mediaExtractor = new MediaExtractor();
        byte[] bArr2 = new byte[8192];
        ?? r14 = 0;
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = this.a.getAssets().openFd(str);
            try {
                mediaExtractor.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                AbstractC8254uh3.a(assetFileDescriptorOpenFd, null);
                ?? r6 = 0;
                YB0 it = AbstractC9316yf3.o(0, mediaExtractor.getTrackCount()).iterator();
                while (true) {
                    if (!it.Q) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String string = mediaExtractor.getTrackFormat(((Number) next).intValue()).getString("mime");
                    if (string != null && AbstractC8011tn2.u(string, "audio/", false)) {
                        break;
                    }
                }
                Integer num = (Integer) next;
                if (num == null) {
                    try {
                        mediaExtractor.release();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                int iIntValue = num.intValue();
                mediaExtractor.selectTrack(iIntValue);
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(iIntValue);
                String string2 = trackFormat.getString("mime");
                if (string2 == null) {
                    try {
                        mediaExtractor.release();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                ?? CreateDecoderByType = MediaCodec.createDecoderByType(string2);
                CreateDecoderByType.configure(trackFormat, null, null, 0);
                CreateDecoderByType.start();
                try {
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    int integer = trackFormat.getInteger("sample-rate");
                    int integer2 = trackFormat.getInteger("channel-count");
                    boolean z = false;
                    boolean z2 = false;
                    while (i == this.f && !Thread.currentThread().isInterrupted()) {
                        byte[] bArr3 = bArr2;
                        if (!z && (iDequeueInputBuffer = CreateDecoderByType.dequeueInputBuffer(10000L)) >= 0) {
                            ByteBuffer inputBuffer = CreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                            if (inputBuffer == null) {
                                bArr2 = bArr3;
                            } else {
                                int sampleData = mediaExtractor.readSampleData(inputBuffer, r6 == true ? 1 : 0);
                                if (sampleData < 0) {
                                    CreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                    z = true;
                                } else {
                                    CreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                                    mediaExtractor.advance();
                                }
                            }
                        }
                        int iDequeueOutputBuffer = CreateDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                        if (iDequeueOutputBuffer == -2) {
                            boolean z3 = r6 == true ? 1 : 0;
                            MediaFormat outputFormat = CreateDecoderByType.getOutputFormat();
                            integer = outputFormat.getInteger("sample-rate");
                            integer2 = outputFormat.getInteger("channel-count");
                            r6 = z3 ? 1 : 0;
                            bArr2 = bArr3;
                        } else if (iDequeueOutputBuffer != -1) {
                            if (iDequeueOutputBuffer >= 0) {
                                ?? outputBuffer = CreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                if (outputBuffer == 0 || bufferInfo.size <= 0) {
                                    i2 = integer2;
                                    bArr = bArr3;
                                    r1 = 0;
                                } else {
                                    if (!z2) {
                                        if (i != this.f) {
                                            break;
                                        }
                                        c(integer, integer2, c6547oK3 != null ? true : r6 == true ? 1 : 0);
                                        z2 = true;
                                    }
                                    int i3 = bufferInfo.size;
                                    ?? r7 = r6;
                                    while (i3 > 0) {
                                        int i4 = integer2;
                                        int iMin = Math.min(i3, 8192);
                                        byte[] bArr4 = bArr3;
                                        outputBuffer.get(bArr4, r7, iMin);
                                        if (c6547oK3 != null) {
                                            c6547oK3.a(iMin, bArr4);
                                        }
                                        AudioTrack audioTrack2 = this.b;
                                        if (audioTrack2 != null) {
                                            audioTrack2.write(bArr4, 0, iMin);
                                        }
                                        i3 -= iMin;
                                        c6547oK3 = c6547oK2;
                                        bArr3 = bArr4;
                                        integer2 = i4;
                                        r7 = 0;
                                    }
                                    i2 = integer2;
                                    bArr = bArr3;
                                    r1 = r7;
                                }
                                CreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, r1);
                                r0 = r1;
                                if ((bufferInfo.flags & 4) != 0) {
                                    break;
                                }
                            } else {
                                i2 = integer2;
                                r0 = r6 == true ? 1 : 0;
                                bArr = bArr3;
                            }
                            r6 = r0;
                            bArr2 = bArr;
                            integer2 = i2;
                        } else {
                            i2 = integer2;
                            boolean z4 = r6 == true ? 1 : 0;
                            bArr = bArr3;
                            r0 = z4;
                            if (z) {
                                r0 = z4;
                                if ((bufferInfo.flags & 4) != 0) {
                                    break;
                                }
                            }
                            r6 = r0;
                            bArr2 = bArr;
                            integer2 = i2;
                        }
                        c6547oK3 = c6547oK2;
                    }
                    if (i == this.f && (audioTrack = this.b) != null) {
                        try {
                            audioTrack.stop();
                        } catch (Throwable unused3) {
                        }
                    }
                    try {
                        CreateDecoderByType.stop();
                    } catch (Throwable unused4) {
                    }
                    try {
                        CreateDecoderByType.release();
                    } catch (Throwable unused5) {
                    }
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused6) {
                    }
                } catch (Throwable th) {
                    th = th;
                    r14 = CreateDecoderByType;
                    if (r14 != 0) {
                        try {
                            r14.stop();
                        } catch (Throwable unused7) {
                        }
                    }
                    if (r14 != 0) {
                        try {
                            r14.release();
                        } catch (Throwable unused8) {
                        }
                    }
                    try {
                        mediaExtractor.release();
                        throw th;
                    } catch (Throwable unused9) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(assetFileDescriptorOpenFd, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void b() {
        C1563Pa1 c1563Pa1 = this.c;
        if (c1563Pa1 != null) {
            EnvironmentalReverb environmentalReverb = (EnvironmentalReverb) c1563Pa1.P;
            try {
                environmentalReverb.setEnabled(false);
            } catch (Throwable unused) {
            }
            try {
                environmentalReverb.release();
            } catch (Throwable unused2) {
            }
        }
        this.c = null;
        AudioTrack audioTrack = this.b;
        if (audioTrack != null) {
            try {
                audioTrack.pause();
            } catch (Throwable unused3) {
            }
            try {
                audioTrack.flush();
            } catch (Throwable unused4) {
            }
            try {
                audioTrack.release();
            } catch (Throwable unused5) {
            }
        }
        this.b = null;
    }

    public final void c(int i, int i2, boolean z) {
        int i3 = i2 >= 2 ? 12 : 4;
        int minBufferSize = AudioTrack.getMinBufferSize(i, i3, 2);
        if (minBufferSize < 4096) {
            minBufferSize = 4096;
        }
        AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i).setChannelMask(i3).build()).setBufferSizeInBytes(minBufferSize * 2).setTransferMode(1).build();
        audioTrackBuild.play();
        this.b = audioTrackBuild;
        if (z) {
            this.c = AbstractC5030if3.d(audioTrackBuild.getAudioSessionId());
        }
    }

    public final void d() {
        this.f++;
        b();
        Thread thread = this.d;
        if (thread != null && thread.isAlive()) {
            thread.interrupt();
        }
        this.d = null;
    }
}
