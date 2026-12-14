package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageReader;
import android.net.Uri;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.security.crypto.MasterKey;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7889tL1 {
    public final Executor a;
    public C5058im b;
    public GD0 c;
    public C6666om0 d;
    public Rg3 e;
    public C7324rE0 f;
    public C7057qE0 g;
    public C8128uE0 h;
    public C7592sE0 i;
    public final KA j;
    public final boolean k;

    public C7889tL1(Executor executor) {
        KA ka = AZ.a;
        if (ka.d(JR0.class) != null) {
            this.a = new ExecutorC3804e52(executor);
        } else {
            this.a = executor;
        }
        this.j = ka;
        this.k = ka.c(C1974Sz0.class);
    }

    public final C3987em a(C3987em c3987em, int i) throws C0195Bw0 {
        Re3.f(null, c3987em.c == 256);
        this.g.getClass();
        byte[] bArr = (byte[]) c3987em.a;
        try {
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
            BitmapFactory.Options options = new BitmapFactory.Options();
            Rect rect = c3987em.e;
            Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect, options);
            C5423k80 c5423k80 = c3987em.b;
            Objects.requireNonNull(c5423k80);
            Rect rect2 = new Rect(0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
            RectF rectF = CE2.a;
            Matrix matrix = new Matrix(c3987em.g);
            matrix.postTranslate(-rect.left, -rect.top);
            Size size = new Size(bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
            InterfaceC5909ly interfaceC5909ly = c3987em.h;
            if (interfaceC5909ly == null) {
                throw new NullPointerException("Null cameraCaptureResult");
            }
            this.e.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapDecodeRegion.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Objects.requireNonNull(c5423k80);
            return new C3987em(byteArray, c5423k80, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, size, rect2, c3987em.f, matrix, interfaceC5909ly);
        } catch (IOException e) {
            throw new C0195Bw0(1, "Failed to decode JPEG.", e);
        }
    }

    public final InterfaceC1446Nx0 b(C5325jm c5325jm) {
        C8157uL1 c8157uL1 = c5325jm.a;
        C3987em c3987em = (C3987em) this.c.d(c5325jm);
        if ((c3987em.c == 35 || this.k) && this.b.c == 256) {
            C3987em c3987em2 = (C3987em) this.d.C(new C1605Pl(c3987em, c8157uL1.d));
            this.i.getClass();
            Size size = c3987em2.d;
            C7937tX1 c7937tX1 = new C7937tX1(new C7416rb(ImageReader.newInstance(size.getWidth(), size.getHeight(), MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 2)));
            InterfaceC1446Nx0 interfaceC1446Nx0B = ImageProcessingUtil.b(c7937tX1, (byte[]) c3987em2.a);
            c7937tX1.d();
            Objects.requireNonNull(interfaceC1446Nx0B);
            C5423k80 c5423k80 = c3987em2.b;
            Objects.requireNonNull(c5423k80);
            AbstractC5572kh0 abstractC5572kh0 = (AbstractC5572kh0) interfaceC1446Nx0B;
            Size size2 = new Size(abstractC5572kh0.b(), abstractC5572kh0.a());
            abstractC5572kh0.h();
            c3987em = new C3987em(interfaceC1446Nx0B, c5423k80, abstractC5572kh0.h(), size2, c3987em2.e, c3987em2.f, c3987em2.g, c3987em2.h);
        }
        this.h.getClass();
        InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) c3987em.a;
        D52 d52 = new D52(interfaceC1446Nx0, c3987em.d, new C1709Ql(interfaceC1446Nx0.p().c(), interfaceC1446Nx0.p().d(), c3987em.f, c3987em.g));
        d52.d(c3987em.e);
        return d52;
    }

    public final C6666om0 c(C5325jm c5325jm) throws Throwable {
        int length;
        int i;
        byte b;
        int i2 = this.b.c;
        Re3.b("On-disk capture only support JPEG output format. Output format: " + i2, i2 == 256);
        C8157uL1 c8157uL1 = c5325jm.a;
        C3987em c3987emA = (C3987em) this.d.C(new C1605Pl((C3987em) this.c.d(c5325jm), c8157uL1.d));
        if (CE2.b(c3987emA.e, c3987emA.d)) {
            c3987emA = a(c3987emA, c8157uL1.d);
        }
        C7324rE0 c7324rE0 = this.f;
        C6956pr2 c6956pr2 = c8157uL1.a;
        Objects.requireNonNull(c6956pr2);
        c7324rE0.getClass();
        try {
            File fileCreateTempFile = File.createTempFile("CameraX", ".tmp");
            byte[] bArr = (byte[]) c3987emA.a;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    if (AZ.a.d(TH0.class) != null) {
                        int i3 = 2;
                        while (true) {
                            if (i3 + 4 <= bArr.length && (b = bArr[i3]) == -1) {
                                int i4 = i3 + 2;
                                int i5 = ((bArr[i4] & 255) << 8) | (bArr[i3 + 3] & 255);
                                if (b == -1 && bArr[i3 + 1] == -38) {
                                    while (true) {
                                        length = i4 + 2;
                                        if (length <= bArr.length) {
                                            if (bArr[i4] == -1 && bArr[i4 + 1] == -39) {
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            length = bArr.length;
                                            break;
                                        }
                                    }
                                } else {
                                    i3 += i5 + 2;
                                }
                            } else {
                                length = bArr.length;
                                break;
                            }
                        }
                    } else {
                        length = bArr.length;
                    }
                    fileOutputStream.write(bArr, 0, length);
                    fileOutputStream.close();
                    C5423k80 c5423k80 = c3987emA.b;
                    Objects.requireNonNull(c5423k80);
                    try {
                        C9565zc c9565zc = C5423k80.b;
                        C5423k80 c5423k81 = new C5423k80(new C8370v80(fileCreateTempFile.toString()));
                        c5423k80.a(c5423k81);
                        if (c5423k81.b() == 0 && (i = c3987emA.f) != 0) {
                            c5423k81.c(i);
                        }
                        ((Ki3) c6956pr2.S).getClass();
                        c5423k81.d();
                        Uri uriP = null;
                        try {
                            try {
                                if (((Uri) c6956pr2.Q) != null && ((ContentResolver) c6956pr2.P) != null && ((ContentValues) c6956pr2.R) != null) {
                                    uriP = C7324rE0.p(fileCreateTempFile, c6956pr2);
                                }
                                fileCreateTempFile.delete();
                                return new C6666om0(uriP, 25);
                            } catch (IOException unused) {
                                throw new C0195Bw0(1, "Failed to write to OutputStream.", null);
                            }
                        } catch (Throwable th) {
                            fileCreateTempFile.delete();
                            throw th;
                        }
                    } catch (IOException e) {
                        throw new C0195Bw0(1, "Failed to update Exif data", e);
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e2) {
                throw new C0195Bw0(1, "Failed to write to temp file", e2);
            }
        } catch (IOException e3) {
            throw new C0195Bw0(1, "Failed to create temp file.", e3);
        }
    }
}
