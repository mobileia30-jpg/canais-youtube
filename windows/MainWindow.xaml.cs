using System.Diagnostics;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;

namespace CanaisYouTube;

public record Card(string Title, string Subtitle, string? Url = null, ImageSource? Img = null, double W = 300, double H = 200);

public partial class MainWindow : Window
{
    static ImageSource? Foto(string nome)
    {
        try { return new BitmapImage(new Uri($"pack://application:,,,/Images/{nome}.jpg")); }
        catch { return null; }
    }

    static Card Ch(string nome, string id) =>
        new(nome, "", $"https://www.youtube.com/channel/{id}", Foto("ch_" + id.ToLowerInvariant().Replace('-', 'x')), 200, 160);

    static readonly Card[] Groups =
    {
        new("Novelinhas de Frutas", "5 canais", null, Foto("bg_novelinhas"), 300, 200),
        new("Lançamentos de Streams", "5 canais", null, Foto("bg_lancamentos"), 300, 200),
        new("Tecnologia", "5 canais", null, Foto("bg_tecnologia"), 300, 200),
    };

    static readonly Dictionary<string, Card[]> Canais = new()
    {
        ["Novelinhas de Frutas"] = new[]
        {
            Ch("Fruti Novelas", "UCLUppi-GkXhYbDYlp-hlquw"),
            Ch("Novelinha das frutas", "UCV1Td6Q3zpa9bs0HSwsRC8A"),
            Ch("Fruta Drama", "UClvGHurN2ZlF-nsH_ZBXpuw"),
            Ch("Serie de Frutas", "UC4x54GkPxtyplzYmSCTUs2A"),
            Ch("novela de frutas", "UCD2maU4tA8-oAGIbBirMkJw"),
        },
        ["Lançamentos de Streams"] = new[]
        {
            Ch("Netflix Brasil", "UCc1l5mTmAv2GC_PXrBpqyKQ"),
            Ch("Invasão - Dimas", "UC4faEZ010FKfB4HMAgD2Hzw"),
            Ch("Megaflix", "UCOKtMAd1c-Kl0ycEqbm9_Dg"),
            Ch("Noite de Filmes", "UCQDVoD6MryrEDIJoRndD25Q"),
            Ch("NetMovies Ação", "UCSkBHTQr29FdMU8klx-yFCg"),
        },
        ["Tecnologia"] = new[]
        {
            Ch("Canaltech", "UC_bXJnsgwOqEPA_-6N6faKw"),
            Ch("Manual do Usuário", "UCRpxHLcLEzLxRcI7YsWvVuw"),
            Ch("TecMundo", "UCdmGjywrxeOPfC7vDllmSgQ"),
            Ch("Diolinux", "UCEf5U1dB5a2e2S-XUlnhxSA"),
            Ch("Akita", "UCib793mnUOhWymCh2VJKplQ"),
        },
    };
    bool inChannels;

    public MainWindow()
    {
        InitializeComponent();
        Loaded += (_, _) => ShowGroups();
    }

    void ShowGroups()
    {
        inChannels = false;
        TitleText.Text = "Canais YouTube";
        BackButton.Visibility = Visibility.Collapsed;
        Fill(Groups);
    }

    void ShowChannels(Card group)
    {
        inChannels = true;
        TitleText.Text = group.Title;
        BackButton.Visibility = Visibility.Visible;
        Fill(Canais[group.Title]);
    }

    void Fill(Card[] items)
    {
        List.ItemsSource = items;
        List.SelectedIndex = 0;
        FocusSelected();
    }

    void FocusSelected()
    {
        Dispatcher.BeginInvoke(new Action(() =>
        {
            if (List.ItemContainerGenerator.ContainerFromIndex(List.SelectedIndex) is ListBoxItem it)
                it.Focus();
        }), System.Windows.Threading.DispatcherPriority.Loaded);
    }

    void Activate(Card? card)
    {
        if (card == null) return;
        if (card.Url == null) { ShowChannels(card); return; }
        Process.Start(new ProcessStartInfo(card.Url) { UseShellExecute = true });
    }

    void GoBack()
    {
        if (inChannels) ShowGroups();
    }

    void Window_PreviewKeyDown(object sender, KeyEventArgs e)
    {
        switch (e.Key)
        {
            case Key.Enter:
                Activate(List.SelectedItem as Card);
                e.Handled = true;
                break;
            case Key.Escape:
            case Key.Back:
                GoBack();
                e.Handled = true;
                break;
            case Key.Right or Key.Down or Key.Left or Key.Up:
                if (!List.IsKeyboardFocusWithin) { List.Focus(); FocusSelected(); }
                break;
        }
    }

    void Back_Click(object sender, RoutedEventArgs e) => GoBack();

    void List_MouseUp(object sender, MouseButtonEventArgs e)
    {
        var d = e.OriginalSource as DependencyObject;
        while (d != null && d is not ListBoxItem) d = VisualTreeHelper.GetParent(d);
        if (d is ListBoxItem item && item.DataContext is Card c)
        {
            List.SelectedItem = c;
            Activate(c);
        }
    }
}