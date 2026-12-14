package defpackage;

import android.content.Context;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: loaded from: classes.dex */
public final class O90 {
    public static MappedByteBuffer c(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
            AbstractC8254uh3.a(randomAccessFile, null);
            return map;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(randomAccessFile, th);
                throw th2;
            }
        }
    }

    public final synchronized Q90 a(Context context) {
        try {
            Q90 q90 = Q90.n;
            if (q90 != null) {
                return q90;
            }
            Q90 q91 = Q90.p;
            if (q91 != null) {
                return q91;
            }
            Q90 q92 = null;
            if (!AbstractC6078mb0.f(context)) {
                return null;
            }
            C2215Vh1 c2215Vh1 = C2215Vh1.a;
            if (!c2215Vh1.f()) {
                return null;
            }
            try {
                Interpreter interpreter = new Interpreter(c(AbstractC6078mb0.e(context, AbstractC6078mb0.a)), c2215Vh1.d(2));
                List listP = AbstractC0450Ei.P(interpreter.getInputTensor(0).shape());
                if (!listP.equals(AbstractC6820pM.i(1, 640, 640, 3))) {
                    throw new IllegalStateException(("detector input " + listP).toString());
                }
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE detector loaded alone det=" + listP);
                Q90 q93 = new Q90(interpreter, null);
                Q90.p = q93;
                q92 = q93;
                return q92;
            } catch (Throwable th) {
                File file2 = AbstractC3806e6.a;
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                AbstractC3806e6.c("FACE detector load failed " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(160, message) : null));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized Q90 b(Context context) {
        try {
            Q90 q90 = Q90.n;
            if (q90 != null) {
                return q90;
            }
            Q90 q91 = null;
            if (!Q90.o && AbstractC6078mb0.g(context)) {
                if (!C2215Vh1.a.f()) {
                    return null;
                }
                try {
                    Interpreter interpreter = new Interpreter(c(AbstractC6078mb0.e(context, AbstractC6078mb0.a)), C2215Vh1.a.d(2));
                    Interpreter interpreter2 = new Interpreter(c(AbstractC6078mb0.e(context, AbstractC6078mb0.b)), C2215Vh1.a.d(2));
                    List listP = AbstractC0450Ei.P(interpreter.getInputTensor(0).shape());
                    List listP2 = AbstractC0450Ei.P(interpreter2.getInputTensor(0).shape());
                    if (!listP.equals(AbstractC6820pM.i(1, 640, 640, 3))) {
                        throw new IllegalStateException(("detector input " + listP).toString());
                    }
                    if (!listP2.equals(AbstractC6820pM.i(1, 112, 112, 3))) {
                        throw new IllegalStateException(("embedder input " + listP2).toString());
                    }
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("FACE engine loaded det=" + listP + " emb=" + listP2);
                    Q90 q92 = new Q90(interpreter, interpreter2);
                    Q90.n = q92;
                    q91 = q92;
                    return q91;
                } catch (Throwable th) {
                    Q90.o = true;
                    File file2 = AbstractC3806e6.a;
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    AbstractC3806e6.c("FACE engine load failed " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(160, message) : null));
                }
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
