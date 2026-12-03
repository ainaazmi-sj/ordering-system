#include<iostream>
#include<string>
#include<iomanip>
using namespace std;

// Function Prototypes
void chooseSeats(string selectedSeats[], int customerPax, string hallUnavailable[], int unavailableSize, float moviePrice, string orderedCombos[], int comboQuantities[], float comboPrices[], int &comboIndex, float &totalFoodPrice);
void displaySeatLayout(int hall);

int main() {
    string seatNum, movieTitle,customerName, phoneNumber;
    int date, customerPax, movieName, hall, showTime, cinemaLocation;
    float moviePrice, lowest, comboPrice, highest;
    string hallUnavailableSeats[20];
    int unavailableSize = 0;
    string selectedSeats[100];
    
	float comboPrices[10];
    string orderedCombos[10];
    int comboQuantities[10];
    int comboIndex = 0;
    float totalFoodPrice = 0.0;

    cout << "===== Welcome to TGV Cinema =====" << endl;

    // Movie Selection
    cout << "\nSelect available Movie" <<endl;
	cout << "1. Ejen Ali 2 Misi: Satria" << endl;
	cout << "2. Final Destination: " << endl;
	
    while (true) {
        cout << "\nEnter Movie Name (1 or 2): ";
        cin >> movieName;
        if (movieName == 1) {
            hall = 1;
            moviePrice = 19;
            movieTitle = "Ejen Ali 2 Misi: Satria";
            cout << "\nYou selected Ejen Ali 2 Misi: Satria";
			cout << "\nYou will be assigned to Hall 1" << endl;
            break;
        } else if (movieName == 2) {
            hall = 2;
            moviePrice = 19;
            movieTitle = "Final Destination";
            cout << "\nYou selected Final Destination.";
			cout << "\nYou will be assigned to Hall 2" << endl;
            break;
        } else {
            cout << "Invalid Movie Name. Please enter between 1 or 2 only";
        }
    }

    // Date Selection
    cout << "\nSelect available date";
	cout << "\n1. 25 June";
	cout << "\n2. 26 June" << endl;
	
    while (true) {
        cout << "\nEnter date (1 or 2): ";
        cin >> date;
        if (date == 1 ) {
            cout << "\nYou choose 25 June" << endl;
			break;
			} else if (date == 2) {
			cout << "\nYou choose 26 June" << endl;
            break;
        	} else {
            cout << "Invalid date. Please enter between 1 or 2 only";
        }
    }

    // Showtime Selection
    cout << "\nSelect Showtime: ";
	cout << "\n1. 10:00 AM";
	cout << "\n2. 1:00 PM";
	cout << "\n3. 4:00 PM";
	cout << "\n4. 7:00 PM";
    while (true) {
        cout << "\nEnter showtime (1-4): ";
        cin >> showTime;
        if (showTime >= 1 && showTime <= 4) {
            cout << "\nYou selected ";
            switch (showTime) {
                case 1: cout << "10:00 AM" << endl; 
				break;
                case 2: cout << "1:00 PM" << endl; 
				break;
                case 3: cout << "4:00 PM" << endl; 
				break;
                case 4: cout << "7:00 PM" << endl; 
				break;
            }
            break;
        } else {
            cout << "Invalid showtime. Please select between 1 to 4.\n";
        }
    }

    // Pax and Seat Selection
    cout << "\nEnter number of pax: ";
    cin >> customerPax;

    // Load Unavailable Seats
    if (movieName == 1) {
        if (showTime == 1) {
            string temp[] = {"A1", "A2", "B3"};
            unavailableSize = 3;
            for (int i = 0; i < unavailableSize; i++) hallUnavailableSeats[i] = temp[i];
            cout << "\nUnavailable seat = A1, A2, B3\n";
        } else if (showTime == 2) {
            string temp[] = {"C1", "C2", "B1", "B5"};
            unavailableSize = 4;
            for (int i = 0; i < unavailableSize; i++) hallUnavailableSeats[i] = temp[i];
            cout << "\nUnavailable seat = C1, C2, B1, B5\n";
        } else if (showTime == 3) {
            string temp[] = {"A3", "B4", "B6", "C9"};
            unavailableSize = 4;
            for (int i = 0; i < unavailableSize; i++) hallUnavailableSeats[i] = temp[i];
            cout << "\nUnavailable seat = A3, B4, B6, C9\n";
        } else {
            string temp[] = {"A4", "A5", "C3", "C4"};
            unavailableSize = 4;
            for (int i = 0; i < unavailableSize; i++) hallUnavailableSeats[i] = temp[i];
            cout << "\nUnavailable seat = A4, A5, C3, C4\n";
        }
    } else {
        if (showTime == 1) {
            string temp[] = {"A6", "A7", "B2"};
            unavailableSize = 3;
            for (int i = 0; i < unavailableSize; i++) hallUnavailableSeats[i] = temp[i];
            cout << "\nUnavailable seat = A6, A7, B2\n";
        } else if (showTime == 2) {
            string temp[] = {"B3", "B4", "C5"};
            unavailableSize = 3;
            for (int i = 0; i < unavailableSize; i++) hallUnavailableSeats[i] = temp[i];
            cout << "\nUnavailable seat = B3, B4, C5\n";
        } else if (showTime == 3) {
            string temp[] = {"A1", "C1", "C2", "C3"};
            unavailableSize = 4;
            for (int i = 0; i < unavailableSize; i++) hallUnavailableSeats[i] = temp[i];
            cout << "\nUnavailable seat = A1, C1, C2, C3\n";
        } else {
            string temp[] = {"A10", "B10", "C10"};
            unavailableSize = 3;
            for (int i = 0; i < unavailableSize; i++) hallUnavailableSeats[i] = temp[i];
            cout << "\nUnavailable seat = A10, B10, C10\n";
        }
    }

    displaySeatLayout(hall);
    chooseSeats(selectedSeats, customerPax, hallUnavailableSeats, unavailableSize, moviePrice,
                orderedCombos, comboQuantities, comboPrices, comboIndex, totalFoodPrice);
    
	cout << "\nEnter your name: ";
	cin.ignore();
	getline(cin, customerName);
	
	cout << "Enter your phone number: ";
	getline(cin, phoneNumber);
	
    float totalMoviePrice = moviePrice * customerPax;
    float finalTotal = totalMoviePrice + totalFoodPrice;

    // Display Receipt
    cout << "\n====================== RECEIPT ======================\n";
    cout << "Movie:            " << movieTitle << "\n";
    cout << "Date:             " << (date == 1 ? "25 June" : "26 June") << "\n";

    string showTimeStr;
    switch (showTime) {
        case 1: showTimeStr = "10:00 AM"; 
		break;
        case 2: showTimeStr = "1:00 PM"; 
		break;
        case 3: showTimeStr = "4:00 PM"; 
		break;
        case 4: showTimeStr = "7:00 PM"; 
		break;
    }

    cout << "Showtime:         " << showTimeStr << "\n";
    cout << "Pax:              " << customerPax << "\n";
    
    cout << "Customer Name:    " << customerName << "\n";
    cout << "Phone Number:     " << phoneNumber << "\n";

    cout << "\nSelected Seats:   ";
    for (int i = 0; i < customerPax; i++) {
        cout << selectedSeats[i];
        if (i < customerPax - 1) cout << ", ";
    }

    cout << "\n\nFood Combos Ordered:\n";
    if (comboIndex == 0) {
        cout << "  None\n";
    } else {
        for (int i = 0; i < comboIndex; i++) {
            cout << "  - " << orderedCombos[i] << " x" << comboQuantities[i] << "\n";
        }
    }

    cout << "\n-----------------------------------------------------\n";
    cout << "Tickets Total:    RM" << fixed << setprecision(2) << totalMoviePrice << "\n";
    cout << "Total Combo:      RM" << totalFoodPrice << "\n";
    cout << "Total Amount:     RM" << finalTotal << "\n";
    cout << "=====================================================\n";
    
    highest = comboPrices[0];
    lowest = comboPrices[0];
    
    for (int i = 1; i < comboIndex; i++) {
    	if (comboPrices[i] > highest)
    		highest = comboPrices[i];
    	if (comboPrices[i] < lowest)
    		lowest = comboPrices[i];
	}
	
	float average = totalFoodPrice / comboIndex;
	
	cout << "\n=============== FOOD COMBO STATISTICS ===============\n";
    cout << "Total Combo Price:       RM" << fixed << setprecision(2) << totalFoodPrice << endl;
    cout << "Average Combo Price:     RM" << average << endl;
    cout << "Most Expensive Combo:    RM" << highest << endl;
    cout << "Least Expensive Combo:   RM" << lowest << endl;
    cout << "=====================================================\n";
    
    return 0;
}

void displaySeatLayout(int hall) {
    cout << "\n         ~~ SEAT AVAILABILITY (HALL " << hall << ") ~~\n";
    cout << "__________________________________________________\n";
    cout << "                      SCREEN                      \n";
    cout << "__________________________________________________\n";

    if (hall == 1 || hall == 2) {
        cout << " ---  ---  ---  ---  ---  ---  ---  ---  ---  --- \n";
        cout << "|   ||   ||   ||   ||   ||   ||   ||   ||   ||   |\n";
        cout << " ---  ---  ---  ---  ---  ---  ---  ---  ---  ---\n";
        cout << "  D1   D2   D3   D4   D5   D6   D7   D8   D9  D10\n";
        cout << " ---  ---  ---  ---  ---  ---  ---  ---  ---  --- \n";
        cout << "|   ||   ||   ||   ||   ||   ||   ||   ||   ||   |\n";
        cout << " ---  ---  ---  ---  ---  ---  ---  ---  ---  ---\n";
        cout << "  C1   C2   C3   C4   C5   C6   C7   C8   C9  C10\n";
        cout << " ---  ---  ---  ---  ---  ---  ---  ---  ---  --- \n";
        cout << "|   ||   ||   ||   ||   ||   ||   ||   ||   ||   |\n";
        cout << " ---  ---  ---  ---  ---  ---  ---  ---  ---  ---\n";
        cout << "  B1   B2   B3   B4   B5   B6   B7   B8   B9  B10\n";
        cout << " ---  ---  ---  ---  ---  ---  ---  ---  ---  --- \n";
        cout << "|   ||   ||   ||   ||   ||   ||   ||   ||   ||   |\n";
        cout << " ---  ---  ---  ---  ---  ---  ---  ---  ---  ---\n";
        cout << "  A1   A2   A3   A4   A5   A6   A7   A8   A9  A10\n";
    }
}

void chooseSeats(string selectedSeats[], int customerPax, string hallUnavailable[], int unavailableSize, float moviePrice,
                 string orderedCombos[], int comboQuantities[], float comboPrices[], int &comboIndex, float &totalFoodPrice) {
    string seatNum;
    int selectedCount = 0;

    while (selectedCount < customerPax) {
        cout << "\nSelect seat " << (selectedCount + 1) << " of " << customerPax << " (e.g. A1): ";
        cin >> seatNum;

        bool taken = false;
        for (int i = 0; i < unavailableSize; i++) {
            if (seatNum == hallUnavailable[i]) {
                taken = true;
                break;
            }
        }

        for (int i = 0; i < selectedCount; i++) {
            if (seatNum == selectedSeats[i]) {
                taken = true;
                break;
            }
        }

        if (taken) {
            cout << "Seat " << seatNum << " is already taken or selected. Choose another.\n";
        } else {
            selectedSeats[selectedCount] = seatNum;
            cout << "Seat " << seatNum << " selected.\n";
            selectedCount++;
        }
    }

    char foodChoice;
    int comboSelection, quantity;
    float comboPrice = 0.0;
    
    cout << "\nWould you like to add a food combo? (Y/N): ";
    cin >> foodChoice;

    do {

        if (foodChoice == 'Y' || foodChoice == 'y') {
            cout << "\nSelect Combo:\n";
            cout << "1. Combo 1 - Popcorn + Drink (RM20)\n";
            cout << "2. Combo 2 - Nachos + Drink (RM25)\n";
            cout << "3. Combo 3 - Hotdog + Drink (RM22)\n";
            cout << "Enter combo selection (1-3): ";
            cin >> comboSelection;

            cout << "Enter quantity: ";
            cin >> quantity;

            string comboName;
            switch (comboSelection) {
                case 1: comboPrice = 20.0; comboName = "Combo 1 - Popcorn + Drink"; 
				break;
                case 2: comboPrice = 25.0; comboName = "Combo 2 - Nachos + Drink"; 
				break;
                case 3: comboPrice = 22.0; comboName = "Combo 3 - Hotdog + Drink"; 
				break;
                default:
                    cout << "Invalid combo selected. No combo added.\n";
                    comboPrice = 0.0;
                    quantity = 0;
                    comboName = "";
                    break;
            }

            if (comboPrice > 0.0) {
                orderedCombos[comboIndex] = comboName;
                comboQuantities[comboIndex] = quantity;
                comboPrices[comboIndex] = comboPrice;
                comboIndex++;

                float currentTotal = comboPrice * quantity;
                totalFoodPrice += currentTotal;

                cout << "Added: " << comboName << " x" << quantity << " (RM" << currentTotal << ")\n";
            }
        } else {
            break;
        }
        cout << "\nWould you like to continue ordering combos? (Y/N): ";
        cin >> foodChoice;

    } while (foodChoice == 'Y' || foodChoice == 'y');
}

