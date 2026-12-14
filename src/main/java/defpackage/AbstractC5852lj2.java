package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: lj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5852lj2 {
    public static C6385nj a(Context context) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd("hasi/yamnet.tflite");
        try {
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor());
            try {
                MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
                AbstractC8254uh3.a(fileInputStream, null);
                AbstractC8254uh3.a(assetFileDescriptorOpenFd, null);
                Interpreter interpreter = new Interpreter(map, C2215Vh1.a.d(1));
                try {
                    return new C6385nj(interpreter);
                } catch (Throwable th) {
                    interpreter.close();
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(fileInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC8254uh3.a(assetFileDescriptorOpenFd, th4);
                throw th5;
            }
        }
    }
}
