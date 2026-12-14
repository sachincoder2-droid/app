package defpackage;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: renamed from: Cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0214Cb extends Handler {
    public static final C0214Cb a = new C0214Cb();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int i;
        int iMin;
        CopyOnWriteArraySet copyOnWriteArraySet = AbstractC0110Bb.a;
        String loggerName = logRecord.getLoggerName();
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i = 5;
        } else {
            i = logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = logRecord.getMessage();
        Throwable thrown = logRecord.getThrown();
        String strP0 = (String) AbstractC0110Bb.b.get(loggerName);
        if (strP0 == null) {
            strP0 = AbstractC5868ln2.p0(23, loggerName);
        }
        if (Log.isLoggable(strP0, i)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i2 = 0;
            while (i2 < length) {
                int iK = AbstractC5868ln2.K(message, '\n', i2, false, 4);
                if (iK == -1) {
                    iK = length;
                }
                while (true) {
                    iMin = Math.min(iK, i2 + 4000);
                    Log.println(i, strP0, message.substring(i2, iMin));
                    if (iMin >= iK) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }
}
