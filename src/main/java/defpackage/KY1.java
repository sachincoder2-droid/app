package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class KY1 extends Thread {
    public static final ConcurrentHashMap W = new ConcurrentHashMap();
    public final File O;
    public final Surface P;
    public final Semaphore Q;
    public final C5410k52 R;
    public volatile boolean S;
    public volatile long T;
    public volatile boolean U;
    public volatile long V;

    public KY1(File file, Surface surface, Semaphore semaphore, long j, C5410k52 c5410k52) {
        super("maya-scene-loop");
        this.O = file;
        this.P = surface;
        this.Q = semaphore;
        this.R = c5410k52;
        this.T = j;
    }

    public static boolean a(MediaCodec mediaCodec) {
        Object nu1;
        if (Build.VERSION.SDK_INT < 29) {
            String lowerCase = mediaCodec.getName().toLowerCase(Locale.ROOT);
            return (AbstractC8011tn2.u(lowerCase, "omx.google.", false) || AbstractC8011tn2.u(lowerCase, "c2.android.", false)) ? false : true;
        }
        try {
            nu1 = Boolean.valueOf(mediaCodec.getCodecInfo().isHardwareAccelerated());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [Q50] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    public static MediaCodec c(int i, String str, int i2) {
        ?? arrayList;
        Object nu1;
        if (str.equalsIgnoreCase("video/avc")) {
            HY1 hy1 = HY1.a;
            if (HY1.c) {
                arrayList = Q50.O;
            } else {
                List list = (List) HY1.b.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                    HY1 hy2 = HY1.a;
                    if (HY1.a(mediaCodecInfo)) {
                        try {
                            nu1 = Boolean.valueOf(mediaCodecInfo.getCapabilitiesForType("video/avc").getVideoCapabilities().isSizeSupported(i, i2));
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (nu1 instanceof NU1) {
                            nu1 = obj2;
                        }
                        if (((Boolean) nu1).booleanValue()) {
                            arrayList2.add(obj);
                        }
                    }
                }
                arrayList = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MediaCodecInfo) it.next()).getName());
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    return MediaCodec.createByCodecName((String) it2.next());
                } catch (Exception unused) {
                }
            }
        }
        try {
            return MediaCodec.createDecoderByType(str);
        } catch (IOException e) {
            throw new IllegalStateException(AbstractC1329Mu.h("no decoder available: ", e.getMessage()));
        }
    }

    public final JY1 b(MediaExtractor mediaExtractor, MediaFormat mediaFormat) throws IY1, InterruptedException {
        long j;
        double integer;
        int i;
        long sampleTime = mediaExtractor.getSampleTime();
        if (sampleTime < 0) {
            throw new IY1("clip has no frames");
        }
        long j2 = mediaFormat.containsKey("durationUs") ? mediaFormat.getLong("durationUs") : -1L;
        mediaExtractor.seekTo(j2 > 0 ? sampleTime + j2 : 2305843009213693951L, 0);
        long sampleTime2 = mediaExtractor.getSampleTime();
        if (sampleTime2 < 0 && j2 > 2000000) {
            mediaExtractor.seekTo((sampleTime + j2) - 2000000, 0);
            sampleTime2 = mediaExtractor.getSampleTime();
        }
        if (sampleTime2 < 0) {
            mediaExtractor.seekTo(sampleTime, 2);
            sampleTime2 = mediaExtractor.getSampleTime();
        }
        long jMax = sampleTime2;
        int i2 = 1;
        while (true) {
            if (!this.S && mediaExtractor.advance()) {
                j = j2;
                long sampleTime3 = mediaExtractor.getSampleTime();
                if (sampleTime3 < 0) {
                    break;
                }
                jMax = Math.max(jMax, sampleTime3);
                i2++;
                j2 = j;
            } else {
                j = j2;
                break;
            }
        }
        if (this.S) {
            throw new InterruptedException();
        }
        if (jMax <= sampleTime) {
            throw new IY1("clip has one frame");
        }
        if (i2 > 1) {
            integer = (jMax - sampleTime2) / ((double) (i2 - 1));
        } else {
            if (!mediaFormat.containsKey("frame-rate")) {
                throw new IY1("clip has no frame rate");
            }
            integer = 1000000.0d / ((double) mediaFormat.getInteger("frame-rate"));
        }
        long jM = AbstractC7404rY0.m((jMax - sampleTime) + integer);
        if (j2 > 0) {
            i = 2;
            if (Math.abs(j - jM) >= integer / ((double) 2)) {
            }
            mediaExtractor.seekTo(sampleTime, i);
            return new JY1(integer, sampleTime, j);
        }
        i = 2;
        j = jM;
        mediaExtractor.seekTo(sampleTime, i);
        return new JY1(integer, sampleTime, j);
    }

    public final void d() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Semaphore semaphore = this.Q;
        if (!semaphore.tryAcquire(2500L, timeUnit)) {
            throw new IllegalStateException("surface still in use");
        }
        try {
            if (this.S) {
                throw new InterruptedException();
            }
            e();
            semaphore.release();
        } catch (Throwable th) {
            semaphore.release();
            throw th;
        }
    }

    public final void e() throws Throwable {
        MediaCodec mediaCodecC;
        MediaFormat trackFormat;
        long j;
        long j2;
        long j3;
        int i;
        String str = "%.2f";
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            if (!this.O.isFile() || this.O.length() <= 0) {
                throw new IY1("file is gone");
            }
            mediaExtractor.setDataSource(this.O.getAbsolutePath());
            if (this.S) {
                throw new InterruptedException();
            }
            int trackCount = mediaExtractor.getTrackCount();
            int i2 = 0;
            while (true) {
                if (i2 >= trackCount) {
                    i2 = -1;
                    trackFormat = null;
                    break;
                }
                trackFormat = mediaExtractor.getTrackFormat(i2);
                String string = trackFormat.getString("mime");
                if (string != null && AbstractC8011tn2.u(string, "video/", false)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0 || trackFormat == null) {
                throw new IY1("no video track");
            }
            mediaExtractor.selectTrack(i2);
            String str2 = this.O.getAbsolutePath() + "|" + this.O.length() + "|" + this.O.lastModified();
            ConcurrentHashMap concurrentHashMap = W;
            JY1 jy1B = (JY1) concurrentHashMap.get(str2);
            if (jy1B == null) {
                jy1B = b(mediaExtractor, trackFormat);
                concurrentHashMap.put(str2, jy1B);
            }
            long j4 = jy1B.a;
            long j5 = jy1B.b;
            double d = 1000000.0d / jy1B.c;
            if (this.S) {
                throw new InterruptedException();
            }
            String string2 = trackFormat.getString("mime");
            int integer = trackFormat.getInteger("width");
            int integer2 = trackFormat.getInteger("height");
            mediaCodecC = c(integer, string2, integer2);
            try {
                if (Math.max(integer, integer2) > 1600 && !a(mediaCodecC)) {
                    throw new IllegalStateException("only the software decoder was free (" + mediaCodecC.getName() + ")");
                }
                C5410k52 c5410k52 = this.R;
                KY1 ky1 = ((C2195Vc1) c5410k52.O).k;
                Object obj = ((C5766lQ1) c5410k52.P).O;
                if (ky1 == (obj == null ? null : (KY1) obj)) {
                    ((C2195Vc1) c5410k52.O).A.n = integer;
                    ((C2195Vc1) c5410k52.O).A.o = integer2;
                }
                mediaCodecC.configure(trackFormat, this.P, (MediaCrypto) null, 0);
                if (this.S) {
                    throw new InterruptedException();
                }
                mediaCodecC.start();
                long j6 = AbstractC9316yf3.j(this.T, 0L, Math.max(0L, j5 - ((long) jy1B.c)));
                mediaExtractor.seekTo(j4 + j6, 0);
                String name = mediaCodecC.getName();
                String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                long j7 = 1000;
                long j8 = j4;
                String str4 = name + " " + integer + "x" + integer2 + " fps=" + str3 + " loop=" + (j5 / j7) + "ms resume=" + (j6 / j7) + "ms";
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                long jNanoTime = System.nanoTime();
                long jNanoTime2 = System.nanoTime();
                boolean z = true;
                long j9 = 0;
                long j10 = 0;
                long jMax = 0;
                long j11 = 0;
                long j12 = Long.MIN_VALUE;
                while (!this.S) {
                    long j13 = 2000;
                    String str5 = str;
                    int iDequeueInputBuffer = mediaCodecC.dequeueInputBuffer(2000L);
                    if (iDequeueInputBuffer >= 0) {
                        ByteBuffer inputBuffer = mediaCodecC.getInputBuffer(iDequeueInputBuffer);
                        int sampleData = mediaExtractor.readSampleData(inputBuffer, 0);
                        if (sampleData < 0) {
                            j = j8;
                            mediaExtractor.seekTo(j, 2);
                            long j14 = j9 + j5;
                            int sampleData2 = mediaExtractor.readSampleData(inputBuffer, 0);
                            if (sampleData2 < 0) {
                                throw new IOException("clip unreadable after the wrap");
                            }
                            i = sampleData2;
                            j3 = j14;
                        } else {
                            j = j8;
                            j3 = j9;
                            i = sampleData;
                        }
                        mediaCodecC.queueInputBuffer(iDequeueInputBuffer, 0, i, (mediaExtractor.getSampleTime() - j) + j3, 0);
                        mediaExtractor.advance();
                        j9 = j3;
                        j13 = 2000;
                    } else {
                        jNanoTime = jNanoTime;
                        j = j8;
                    }
                    int iDequeueOutputBuffer = mediaCodecC.dequeueOutputBuffer(bufferInfo, j13);
                    if (iDequeueOutputBuffer >= 0) {
                        jNanoTime2 = System.nanoTime();
                        long j15 = bufferInfo.presentationTimeUs;
                        MediaCodec.BufferInfo bufferInfo2 = bufferInfo;
                        long j16 = j;
                        long j17 = j15 % j5;
                        if (!z || j15 >= j6) {
                            long jNanoTime3 = System.nanoTime();
                            long j18 = j15 * 1000;
                            if (j12 == Long.MIN_VALUE) {
                                j12 = (jNanoTime3 + 24000000) - j18;
                            }
                            long j19 = j12 + j18;
                            long j20 = jNanoTime3 - j19;
                            if (j20 > 200000000) {
                                j12 = (jNanoTime3 + 24000000) - j18;
                                j19 = j12 + j18;
                                j2 = 0;
                            } else {
                                j2 = j20;
                            }
                            long j21 = j6;
                            long j22 = j19;
                            long j23 = (j22 - 24000000) - jNanoTime3;
                            if (j23 > 0) {
                                Thread.sleep(j23 / 1000000, (int) (j23 % 1000000));
                            }
                            if (this.S) {
                                mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                break;
                            }
                            z = false;
                            mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, j22);
                            this.T = j17;
                            this.V++;
                            C5410k52 c5410k53 = this.R;
                            KY1 ky2 = ((C2195Vc1) c5410k53.O).k;
                            Object obj2 = ((C5766lQ1) c5410k53.P).O;
                            if (ky2 == (obj2 == null ? null : (KY1) obj2)) {
                                ((C2195Vc1) c5410k53.O).m = j17;
                            }
                            this.U = true;
                            long jNanoTime4 = System.nanoTime();
                            j11++;
                            if (j11 == 30) {
                                C5410k52 c5410k54 = this.R;
                                c5410k54.getClass();
                                File file = AbstractC3806e6.a;
                                AbstractC3806e6.c("WALLPAPER scene playing " + ((C3724dn) c5410k54.Q).a + " " + str4);
                            }
                            if (j2 > 0) {
                                j10++;
                                jMax = Math.max(jMax, j2);
                            }
                            long j24 = j10;
                            if (j11 % 1200 == 0) {
                                long jNanoTime5 = System.nanoTime();
                                String str6 = String.format(str5, Arrays.copyOf(new Object[]{Double.valueOf(1200 / ((jNanoTime5 - jNanoTime) / 1.0E9d))}, 1)) + " fps shown, late " + j24 + " of 1200, worst " + (jMax / 1000000) + " ms";
                                if (j11 == 1200) {
                                    C5410k52 c5410k55 = this.R;
                                    c5410k55.getClass();
                                    File file2 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("WALLPAPER scene stats " + ((C3724dn) c5410k55.Q).a + " " + str6);
                                }
                                str = str5;
                                jMax = 0;
                                bufferInfo = bufferInfo2;
                                j8 = j16;
                                jNanoTime = jNanoTime5;
                                j6 = j21;
                                jNanoTime2 = jNanoTime4;
                                j10 = 0;
                            } else {
                                j10 = j24;
                                bufferInfo = bufferInfo2;
                                j8 = j16;
                                str = str5;
                                j6 = j21;
                                jNanoTime = jNanoTime;
                                jNanoTime2 = jNanoTime4;
                            }
                        } else {
                            mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, false);
                            bufferInfo = bufferInfo2;
                            j8 = j16;
                        }
                    } else {
                        if (System.nanoTime() - jNanoTime2 > 3000000000L) {
                            throw new IllegalStateException("decoder stalled");
                        }
                        j8 = j;
                    }
                    str = str5;
                    jNanoTime = jNanoTime;
                }
                try {
                    mediaCodecC.stop();
                } catch (Throwable unused) {
                }
                try {
                    mediaCodecC.release();
                } catch (Throwable unused2) {
                }
                try {
                    mediaExtractor.release();
                } catch (Throwable unused3) {
                }
            } catch (Throwable th) {
                th = th;
                if (mediaCodecC != null) {
                    try {
                        mediaCodecC.stop();
                    } catch (Throwable unused4) {
                    }
                    try {
                        mediaCodecC.release();
                    } catch (Throwable unused5) {
                    }
                }
                try {
                    mediaExtractor.release();
                    throw th;
                } catch (Throwable unused6) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            mediaCodecC = null;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        String str = "";
        int i = 0;
        boolean z2 = false;
        while (true) {
            if (i >= 3) {
                z = z2;
                break;
            }
            if (!this.S) {
                i++;
                long j = this.V;
                try {
                    d();
                    return;
                } catch (InterruptedException unused) {
                    return;
                } catch (Throwable th) {
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    String strG = NK.g(simpleName, ": ", AbstractC5868ln2.p0(80, message));
                    if (this.V - j > 300) {
                        i = 1;
                    }
                    z2 = ((th instanceof IY1) || (th instanceof IOException)) && !this.U;
                    if (i >= 3) {
                        z = z2;
                        str = strG;
                        break;
                    } else {
                        try {
                            Thread.sleep(((long) i) * 400);
                            str = strG;
                        } catch (InterruptedException unused2) {
                            return;
                        }
                    }
                }
            } else {
                return;
            }
        }
        if (this.S) {
            return;
        }
        C5410k52 c5410k52 = this.R;
        c5410k52.getClass();
        File file = AbstractC3806e6.a;
        String str2 = ((C3724dn) c5410k52.Q).a;
        StringBuilder sb = new StringBuilder("WALLPAPER scene gave up ");
        sb.append(str2);
        sb.append(" fileFault=");
        sb.append(z);
        sb.append(": ");
        AbstractC0094Ax.y(sb, str);
        C2195Vc1 c2195Vc1 = (C2195Vc1) c5410k52.O;
        AbstractC5030if3.f(c2195Vc1.x, null, 0, new C1779Rc1(c2195Vc1, this, z, (C3724dn) c5410k52.Q, (MayaWallpaperService) c5410k52.R, null), 3);
    }
}
