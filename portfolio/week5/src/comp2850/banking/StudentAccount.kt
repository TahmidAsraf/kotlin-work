// COMP2850 Portfolio: Week 5
// StudentAccount class

package comp2850.banking

//maximum allowed overdraft

const val MAX_OVERDRAFT = 100

class StudentAccount(holder : String) : BankAccount(holder ) {

    //set the default overdraft and check its range
    var overdraft: Int= 0
        set(value) {
            require( value in 0..MAX_OVERDRAFT) {
                "Overdraft must be between 0 and 100"

            }

            field = value
        }

    // takeout  money withoutgoing over the overdraft limit
    override fun withdraw(amount: Int) {
        require(amount > 0) {

            "Withdrawal amount must be greater than 0"

        }


        require(balance.toLong() - amount >= -overdraft) {

            "Insufficient funds for withdrawal"
        }

        balance -= amount
    }

    //Check if further withdrawals are possible
    fun withdrawalsAllowed(): Boolean {

        return balance > -overdraft

    }

    //return the account details in the required format
    override fun toString(): String {

        return "Account for $holder, balance = $balance (overdraft = $overdraft)"

    }
}