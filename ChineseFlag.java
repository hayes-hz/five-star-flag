import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;

public class ChineseFlag extends JPanel {
    // 国旗标准比例：长:高 = 3:2
    private static final int FLAG_WIDTH = 900;
    private static final int FLAG_HEIGHT = 600;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        // 按窗口实际大小等比缩放旗面（保持3:2），贴左上角摆放
        int panelW = getWidth();
        int panelH = getHeight();
        double fit = Math.min(panelW / (double) FLAG_WIDTH, panelH / (double) FLAG_HEIGHT);
        double scale = fit * 0.85; // 整体缩小一点
        double offX = 0;
        double offY = 0;

        // 先把整个窗口背景填成旗面红，最大化时不留灰边
        g2d.setColor(new Color(222, 0, 0));
        g2d.fillRect(0, 0, panelW, panelH);

        g2d.translate(offX, offY);
        g2d.scale(scale, scale);

        // 1. 绘制红色旗面
        g2d.setColor(new Color(222, 0, 0)); // 标准中国红
        g2d.fillRect(0, 0, FLAG_WIDTH, FLAG_HEIGHT);

        // 2. 绘制大五角星
        double bigStarRadius = FLAG_HEIGHT * 3.0 / 20; // 外接圆半径（直径为3/10旗高）
        double bigStarX = FLAG_WIDTH / 6.0; // 大星中心X坐标（左1/6处）
        double bigStarY = FLAG_HEIGHT / 4.0; // 大星中心Y坐标（上1/4处）
        Shape bigStar = createPentacle(bigStarX, bigStarY, bigStarRadius, -Math.PI / 2);
        g2d.setColor(new Color(255, 215, 0)); // 标准金黄色
        g2d.fill(bigStar);

        // 3. 绘制四颗小五角星
        double smallStarRadius = FLAG_HEIGHT * 1.0 / 20; // 外接圆半径（直径为1/10旗高）
        // 小星中心坐标（国旗法标准：左上方1/4长方形分十等分竖、十五等分横，1格=H/20）
        // 四点：上二下八左十右五、上四下六左十二右三、上七下三左十二右三、上九下一左十右五
        double[][] smallStars = {
                {FLAG_WIDTH / 3.0, FLAG_HEIGHT / 10.0},          // (0.5H, 0.1H)
                {FLAG_WIDTH / 2.5, FLAG_HEIGHT / 5.0},           // (0.6H, 0.2H)
                {FLAG_WIDTH / 2.5, FLAG_HEIGHT * 7.0 / 20.0},    // (0.6H, 0.35H)
                {FLAG_WIDTH / 3.0, FLAG_HEIGHT * 9.0 / 20.0}     // (0.5H, 0.45H)
        };

        for (double[] pos : smallStars) {
            double x = pos[0];
            double y = pos[1];
            // 计算小星朝向：角尖正对大星中心
            double angle = Math.atan2(bigStarY - y, bigStarX - x);
            Shape smallStar = createPentacle(x, y, smallStarRadius, angle);
            g2d.fill(smallStar);
        }

        g2d.dispose();
    }

    /**
     * 创建五角星形状
     * @param centerX 中心X坐标
     * @param centerY 中心Y坐标
     * @param radius 外接圆半径
     * @param angle 旋转角度（弧度）
     * @return 五角星Shape对象
     */
    private Shape createPentacle(double centerX, double centerY, double radius, double angle) {
        final double arc = Math.PI / 5;
        final double innerRadius = radius * Math.sin(Math.PI / 10) / Math.sin(3 * Math.PI / 10);
        GeneralPath path = new GeneralPath();

        // 生成五角星顶点（外顶点和内顶点交替）
        for (int i = 0; i < 5; i++) {
            // 外顶点
            double outerX = centerX + radius * Math.cos(angle + 2 * i * arc);
            double outerY = centerY + radius * Math.sin(angle + 2 * i * arc);
            if (i == 0) {
                path.moveTo(outerX, outerY);
            } else {
                path.lineTo(outerX, outerY);
            }

            // 内顶点
            double innerX = centerX + innerRadius * Math.cos(angle + (2 * i + 1) * arc);
            double innerY = centerY + innerRadius * Math.sin(angle + (2 * i + 1) * arc);
            path.lineTo(innerX, innerY);
        }
        path.closePath();
        return path;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("五星红旗");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(FLAG_WIDTH, FLAG_HEIGHT);
            frame.setLocationRelativeTo(null);
            frame.add(new ChineseFlag());
            frame.setVisible(true);
        });
    }
}
